package id.my.apm.spring_boot_restful_api.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDateTime;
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
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Area;
import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.entity.Packet;
import id.my.apm.spring_boot_restful_api.domain.entity.Seller;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.PacketRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.SellerRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.security.BCrypt;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class SellerAppTest {
    
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private CourierRepository courierRepository;

    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private PacketRepository packetRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        packetRepository.deleteAll();
        sellerRepository.deleteAll();
        courierRepository.deleteAll();
        areaRepository.deleteAll();
    }

    @AfterEach
    void setDown() {
        packetRepository.deleteAll();
        sellerRepository.deleteAll();
        courierRepository.deleteAll();
        areaRepository.deleteAll();
    }

    @Test
    void getPacketIdNotFound() throws Exception {
        setArea();
        setCourier();
        setSeller();
        setPacket("PK0000000001", 0);

        mockMvc.perform(
                get("/api/seller/packet/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isNotFound()
            ).andDo(result -> {
                WebResponse<PacketResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
            });
    }

    @Test
    void getPacketIdSuccess() throws Exception {
        setArea();
        setCourier();
        setSeller();
        setPacket("PK0000000001", 0);

        mockMvc.perform(
                get("/api/seller/packet/PK0000000001")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isOk()
            ).andDo(result -> {
                WebResponse<PacketResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
                assertEquals("BBB", response.getData().getPickUpCourier());
                assertEquals("PK0000000001", response.getData().getId());
            });
    }

    @Test
    void getPacketPickUpNotFound() throws Exception {
        setArea();
        setCourier();
        setSeller();
        setPacket("PK0000000001", 0);
        setPacket("PK0000000002", 0);

        mockMvc.perform(
                get("/api/seller/packet/pick-up/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isNotFound()
            ).andDo(result -> {
                WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
            });
    }

    @Test
    void getPacketPickUpSuccess() throws Exception {
        setArea();
        setCourier();
        setSeller();
        setPacket("PK0000000001", 0);
        setPacket("PK0000000002", 0);

        mockMvc.perform(
                get("/api/seller/packet/pick-up/qwerty")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isOk()
            ).andDo(result -> {
                WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
                assertEquals("BBB", response.getData().get(0).getPickUpCourier());
                assertEquals("PK0000000001", response.getData().get(0).getId());
                assertEquals("PK0000000002", response.getData().get(1).getId());
            });
    }

    @Test
    void getPacketDeliveryNotFound() throws Exception {
        setArea();
        setCourier();
        setSeller();
        setPacket("PK0000000001", 1);
        setPacket("PK0000000002", 1);

        mockMvc.perform(
                get("/api/seller/packet/delivery/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isNotFound()
            ).andDo(result -> {
                WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
            });
    }

    @Test
    void getPacketDeliverySuccess() throws Exception {
        setArea();
        setCourier();
        setSeller();
        setPacket("PK0000000001", 1);
        setPacket("PK0000000002", 1);

        mockMvc.perform(
                get("/api/seller/packet/delivery/qwerty")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isOk()
            ).andDo(result -> {
                WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
                assertEquals("BBB", response.getData().get(0).getPickUpCourier());
                assertEquals("PK0000000001", response.getData().get(0).getId());
                assertEquals("PK0000000002", response.getData().get(1).getId());
            });
    }

    @Test
    void getPacketDeliveredNotFound() throws Exception {
        setArea();
        setCourier();
        setSeller();
        setPacket("PK0000000001", 2);
        setPacket("PK0000000002", 2);

        mockMvc.perform(
                get("/api/seller/packet/delivered/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isNotFound()
            ).andDo(result -> {
                WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
            });
    }

    @Test
    void getPacketDeliveredSuccess() throws Exception {
        setArea();
        setCourier();
        setSeller();
        setPacket("PK0000000001", 2);
        setPacket("PK0000000002", 2);

        mockMvc.perform(
                get("/api/seller/packet/delivered/qwerty")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isOk()
            ).andDo(result -> {
                WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
                assertEquals("BBB", response.getData().get(0).getPickUpCourier());
                assertEquals("PK0000000001", response.getData().get(0).getId());
                assertEquals("PK0000000002", response.getData().get(1).getId());
            });
    }

    @Test
    void getPacketCancelNotFound() throws Exception {
        setArea();
        setCourier();
        setSeller();
        setPacket("PK0000000001", 4);
        setPacket("PK0000000002", 4);

        mockMvc.perform(
                get("/api/seller/packet/cancel/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isNotFound()
            ).andDo(result -> {
                WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
            });
    }

    @Test
    void getPacketCancelSuccess() throws Exception {
        setArea();
        setCourier();
        setSeller();
        setPacket("PK0000000001", 4);
        setPacket("PK0000000002", 4);

        mockMvc.perform(
                get("/api/seller/packet/cancel/qwerty")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isOk()
            ).andDo(result -> {
                WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
                assertEquals("BBB", response.getData().get(0).getPickUpCourier());
                assertEquals("PK0000000001", response.getData().get(0).getId());
                assertEquals("PK0000000002", response.getData().get(1).getId());
            });
    }

    private void setArea() {
        Area area = new Area();
        area.setAreaCode("AAA");
        area.setRegion("Region");
        area.setIsActive(1);
        areaRepository.save(area);
    }

    private void setCourier() {
        Courier courier = new Courier();
        courier.setInitial("BBB");
        courier.setUsername("courier");
        courier.setPassword("test");
        courier.setName("Courier");
        courier.setAddress("Address");
        courier.setPhone("0812345678");
        courier.setCourierAreaCode("AAA");
        courier.setIsActive(1);
        courier.setToken("test");
        courier.setTokenExpiredAt(System.currentTimeMillis() + 100000000000L);
        courierRepository.save(courier);
    }

    private void setSeller() {
        Seller seller = new Seller();
        seller.setId("qwerty");
        seller.setInitCourier("BBB");
        seller.setUsername("seller");
        seller.setPassword(BCrypt.hashpw("pass", BCrypt.gensalt()));
        seller.setName("Seller");
        seller.setAddress("Address");
        seller.setPhone("0812345678");
        seller.setSellerAreaCode("AAA");
        seller.setIsActive(1);
        seller.setToken("test");
        seller.setTokenExpiredAt(System.currentTimeMillis() + 10000000000L);
        sellerRepository.save(seller);
    }
    
    private void setPacket(String id, Integer status) {
        Courier courier = courierRepository.findByInitial("BBB")
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Courier not Found"));
        Packet packet = new Packet();
        packet.setId(id);
        packet.setCourier(courier);
        packet.setDeliveryCourier("BBB");
        packet.setSellerId("qwerty");
        packet.setPacketAreaCode("AAA");
        packet.setPhotoPacketLabel("http://test.com/uploads/images/test.jpg");
        packet.setPickUpDate(LocalDateTime.now());
        packet.setDeliveryDate(LocalDateTime.now());
        packet.setDeliveredDate(LocalDateTime.now());
        packet.setTransactionDate(LocalDateTime.now());
        packet.setUserTransaction("user");
        packet.setPricePacket(100);
        packet.setShippingCost(10);
        packet.setIsPaidCash(0);
        packet.setIsReturnPacket(0);
        packet.setStatusPacket(status);
        packet.setUpdatedAt(LocalDateTime.now());
        packetRepository.save(packet);
    }
}
