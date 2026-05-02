package id.my.apm.spring_boot_restful_api.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Area;
import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.entity.Packet;
import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.TransactionResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.UpdatePacketRequest;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.PacketRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.UserRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.security.BCrypt;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class PacketTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private CourierRepository courierRepository;

    @Autowired
    private PacketRepository packetRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        packetRepository.deleteAll();
        courierRepository.deleteAll();
        areaRepository.deleteAll();
        userRepository.deleteAll();
    }

    @AfterEach
    void setDown() {
        packetRepository.deleteAll();
        courierRepository.deleteAll();
        areaRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void updatePacketUnauthorized() throws Exception {

        UpdatePacketRequest request = new UpdatePacketRequest();

        mockMvc.perform(
                patch("/api/users/packets")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpectAll(
                status().isUnauthorized()
        ).andDo(result -> {
            WebResponse<PacketResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void updatePacketNotFound() throws Exception {
        setUser();
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now().minusDays(1), 0);

        UpdatePacketRequest request = new UpdatePacketRequest();
        request.setId("PK0000000002");
        request.setDeliveryCourier("EEE");
        request.setPricePacket(50);

        mockMvc.perform(
                patch("/api/users/packets")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isNotFound()
        ).andDo(result -> {
            WebResponse<PacketResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void updatePacketBadRequest() throws Exception {
        setUser();
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now().minusDays(1), 0);

        UpdatePacketRequest request = new UpdatePacketRequest();
        request.setId("PK0000000001");
        request.setTransactionDate("2026-01-20 12:03:44");
        request.setPricePacket(50);

        mockMvc.perform(
                patch("/api/users/packets")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isBadRequest()
        ).andDo(result -> {
            WebResponse<PacketResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void updatePacketSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now().minusDays(1), 0);

        UpdatePacketRequest request = new UpdatePacketRequest();
        request.setId("PK0000000001");
        request.setDeliveryCourier("EEE");
        request.setTransactionDate("20-01-2026 12:03:44");
        request.setUserTransaction("test");
        request.setPricePacket(50);

        mockMvc.perform(
                patch("/api/users/packets")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<PacketResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void getSearchPacketisUnauthorized() throws Exception {
        setUser();
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now().minusDays(1), 0);

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("id", "");
        params.add("pickUpCourier", "BBB");
        params.add("deliveryCourier", "");
        params.add("sellerId", "");
        params.add("packetAreaCode", "");
        params.add("pickUpDate", "");
        params.add("deliveryDate", "");
        params.add("deliveredDate", "");
        params.add("transactionDate", "");
        params.add("userTransaction", "");
        params.add("pricePacket", "");
        params.add("shippingCost", "");
        params.add("isPaidCash", "");
        params.add("isReturnPacket", "");
        params.add("statusPacket", "");
        params.add("page", "0");
        params.add("size", "10");

        mockMvc.perform(
                get("/api/users/packets/search")
                    .queryParams(params)
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("USER-API-TOKEN", "salah")
        ).andExpectAll(
                status().isUnauthorized()
        ).andDo(result -> {
            WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void getSearchPacketSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now().minusDays(1), 0);
        setPacket("PK0000000002", "BBB", LocalDateTime.now().minusDays(1), 1);
        setPacket("PK0000000003", "CCC", LocalDateTime.now(), 0);
        setPacket("PK0000000004", "DDD", LocalDateTime.now(), 0);
        setPacket("PK0000000005", "EEE", LocalDateTime.now().minusDays(1), 0);

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("id", "");
        params.add("pickUpCourier", "EEE");
        params.add("deliveryCourier", "BBB");
        params.add("sellerId", "");
        params.add("packetAreaCode", "");
        params.add("pickUpDate", "");
        params.add("deliveryDate", "");
        params.add("deliveredDate", "");
        params.add("transactionDate", "");
        params.add("userTransaction", "");
        params.add("pricePacket", "");
        params.add("shippingCost", "");
        params.add("isPaidCash", "");
        params.add("isReturnPacket", "");
        params.add("statusPacket", "0");
        params.add("page", "0");
        params.add("size", "200");

        mockMvc.perform(
                get("/api/users/packets/search")
                    .queryParams(params)
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals(1, response.getData().size());
        });
    }

    @Test
    void getTransactionPacketCourierNotFound() throws Exception {
        setUser();
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now(), 0);
        setPacket("PK0000000002", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000003", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000004", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000005", "BBB", LocalDateTime.now(), 2);

        mockMvc.perform(
                get("/api/users/transaction/FFF")
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isNotFound()
        ).andDo(result -> {
            WebResponse<TransactionResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void getTransactionPacketSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now(), 0);
        setPacket("PK0000000002", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000003", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000004", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000005", "BBB", LocalDateTime.now(), 2);

        mockMvc.perform(
                get("/api/users/transaction/BBB")
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<TransactionResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals(400000, response.getData().getTotalDeliveryPrice());
            assertEquals(100000, response.getData().getTotalPricePaidInCash());
            assertEquals(300000, response.getData().getRemainingDeliveryMoney());
            assertEquals(40000, response.getData().getTotalShippingCost());
            assertEquals(8000, response.getData().getTotalFeeShippingCost());
            assertEquals(308000, response.getData().getTotalTransactions());
        });
    }

    @Test
    void deletePacketNotFound() throws Exception {
        setUser();
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now(), 0);

        mockMvc.perform(
                delete("/api/users/packets/ZZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isNotFound()
        ).andDo(result -> {
            WebResponse<String> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void deletePacketSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now(), 0);

        mockMvc.perform(
                delete("/api/users/packets/PK0000000001")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<String> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals(response.getHeader().getStatusCode(), 204);

            Packet packetDB = packetRepository.findById("PK0000000001").orElse(null);
            assertNull(packetDB, "Packet should not exist in the database");
        });
    }

    private void setUser() {
        User user = new User();
        user.setUsername("test");
        user.setPassword(BCrypt.hashpw("pass", BCrypt.gensalt()));
        user.setName("Test");
        user.setToken("test");
        user.setTokenExpiredAt(System.currentTimeMillis() + 10000000000L);
        userRepository.save(user);
    }

    private void setArea() {
        Area area = new Area();
        area.setAreaCode("AAA");
        area.setRegion("Region");
        area.setIsActive(1);
        areaRepository.save(area);
    }

    private void setCourier() {
        List<String> init = new ArrayList<>();
        init.add("BBB");
        init.add("BBB");
        init.add("CCC");
        init.add("DDD");
        init.add("EEE");
        for (int i = 0; i < init.size(); i++) {
            Courier courier = new Courier();
            courier.setInitial(init.get(i));
            courier.setUsername("courier" + i);
            courier.setPassword("test");
            courier.setName("Courier");
            courier.setAddress("Address");
            courier.setPhone("0812345678");
            courier.setCourierAreaCode("AAA");
            courier.setIsActive(1);
            courierRepository.save(courier);
        }
    }

    private void setPacket(String id, String initial, LocalDateTime pickUp, Integer status) {
        Courier courier = courierRepository.findByInitial(initial)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Courier not Found"));
        Packet packet = new Packet();
        packet.setId(id);
        packet.setCourier(courier);
        packet.setDeliveryCourier("BBB");
        packet.setSellerId("qwerty");
        packet.setPacketAreaCode("AAA");
        packet.setPhotoPacketLabel("http://test.com/uploads/images/test.jpg");
        packet.setPickUpDate(pickUp);
        packet.setDeliveryDate(LocalDateTime.now());
        packet.setDeliveredDate(LocalDateTime.now());
        packet.setTransactionDate(LocalDateTime.now());
        packet.setUserTransaction("user");
        packet.setPricePacket(100);
        packet.setShippingCost(10);
        packet.setIsPaidCash(1);
        packet.setIsReturnPacket(0);
        packet.setStatusPacket(status);
        packet.setUpdatedAt(LocalDateTime.now());
        packetRepository.save(packet);
    }
}
