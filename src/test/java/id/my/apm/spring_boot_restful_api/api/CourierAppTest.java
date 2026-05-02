package id.my.apm.spring_boot_restful_api.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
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
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.server.ResponseStatusException;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Area;
import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.entity.Packet;
import id.my.apm.spring_boot_restful_api.domain.model.packets.PacketResponse;
import id.my.apm.spring_boot_restful_api.domain.model.packets.TransactionResponse;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.PacketRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.UserRepository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class CourierAppTest {
    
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
    void uploadWithParamUnauthorized() throws Exception {
        setArea();
        setCourier();

        mockMvc.perform(multipart("/api/packets/upload")
                .file(file)
                .param("data", data)
                
            ).andExpectAll(
                status().isUnauthorized()
            ).andDo(result -> {
                WebResponse<PacketResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
            });
    }

    @Test
    void uploadWithParamBadRequest() throws Exception {
        setArea();
        setCourier();

        mockMvc.perform(multipart("/api/packets/upload")
                .file(file)
                .param("data",
                    "{\"pickUpCourier\": \"BBC\", \"sellerId\": \"\", \"packetAreaCode\": \"AAA\", \"pricePacket\": 150, \"shippingCost\": 10, \"isPaidCash\": 0, \"isReturnPacket\": 0}")
                .header("COURIER-API-TOKEN", "test")
            
            ).andExpectAll(
                status().isBadRequest()
            ).andDo(result -> {
                WebResponse<PacketResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
            });
    }

    @Test
    void uploadWithParamSuccess() throws Exception {
        setArea();
        setCourier();

        mockMvc.perform(multipart("/api/packets/upload")
                .file(file)
                .param("data", data)
                .header("COURIER-API-TOKEN", "test")
            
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
    void getPacketIdNotFound() throws Exception {
        setArea();
        setCourier();
        setPacket("PK0000000001", 0);

        mockMvc.perform(
                get("/api/courier/packet/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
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
        setPacket("PK0000000001", 0);

        mockMvc.perform(
                get("/api/courier/packet/PK0000000001")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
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
        setPacket("PK0000000001", 0);
        setPacket("PK0000000002", 0);

        mockMvc.perform(
                get("/api/courier/packet/pick-up/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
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
        setPacket("PK0000000001", 0);
        setPacket("PK0000000002", 0);

        mockMvc.perform(
                get("/api/courier/packet/pick-up/BBB")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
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
        setPacket("PK0000000001", 1);
        setPacket("PK0000000002", 1);

        mockMvc.perform(
                get("/api/courier/packet/delivery/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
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
        setPacket("PK0000000001", 1);
        setPacket("PK0000000002", 1);

        mockMvc.perform(
                get("/api/courier/packet/delivery/BBB")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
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
        setPacket("PK0000000001", 2);
        setPacket("PK0000000002", 2);

        mockMvc.perform(
                get("/api/courier/packet/delivered/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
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
        setPacket("PK0000000001", 2);
        setPacket("PK0000000002", 2);

        mockMvc.perform(
                get("/api/courier/packet/delivered/BBB")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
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
        setPacket("PK0000000001", 4);
        setPacket("PK0000000002", 4);

        mockMvc.perform(
                get("/api/courier/packet/cancel/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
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
        setPacket("PK0000000001", 4);
        setPacket("PK0000000002", 4);

        mockMvc.perform(
                get("/api/courier/packet/cancel/BBB")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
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
    void packetUpdateIsBeingDeliveryNotFound() throws Exception {
        setArea();
        setCourier();
        setPacket("PK0000000001", 0);
        setPacket("PK0000000002", 0);

        mockMvc.perform(
                put("/api/courier/BBB/packet/delivery/PK0000000003")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isNotFound()
            ).andDo(result -> {
                WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
            });
    }

    @Test
    void packetUpdateIsBeingDeliverySuccess() throws Exception {
        setArea();
        setCourier();
        setPacket("PK0000000001", 0);
        setPacket("PK0000000002", 0);

        mockMvc.perform(
                put("/api/courier/BBB/packet/delivery/PK0000000002")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isOk()
            ).andDo(result -> {
                WebResponse<PacketResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
                assertEquals("BBB", response.getData().getPickUpCourier());
                assertEquals("PK0000000002", response.getData().getId());
                assertEquals(1, response.getData().getStatusPacket());
            });
    }

    @Test
    void packetUpdateHasBeenDeliveredNotFound() throws Exception {
        setArea();
        setCourier();
        setPacket("PK0000000001", 1);
        setPacket("PK0000000002", 1);

        //UpdateCourierAppRequest request = new UpdateCourierAppRequest();

        mockMvc.perform(
                put("/api/courier/BBB/packet/delivered/PK0000000003")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        //.content(objectMapper.writeValueAsString(request))
                        .header("COURIER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isNotFound()
            ).andDo(result -> {
                WebResponse<List<PacketResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
            });
    }

    @Test
    void packetUpdateHasBeenDeliveredSuccess() throws Exception {
        setArea();
        setCourier();
        setPacket("PK0000000001", 1);
        setPacket("PK0000000002", 1);

        mockMvc.perform(
                put("/api/courier/BBB/packet/delivered/PK0000000002")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
            ).andExpectAll(
                    status().isOk()
            ).andDo(result -> {
                WebResponse<PacketResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

                assertNotNull(response.getMessage());
                assertEquals("BBB", response.getData().getPickUpCourier());
                assertEquals("PK0000000002", response.getData().getId());
                assertEquals(2, response.getData().getStatusPacket());
            });
    }

    @Test
    void getTransactionPacketCourierNotFound() throws Exception {
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now(), 0);
        setPacket("PK0000000002", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000003", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000004", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000005", "BBB", LocalDateTime.now(), 2);

        mockMvc.perform(
                get("/api/courier/transaction/FFF")
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("COURIER-API-TOKEN", "test")
        ).andExpectAll(
                status().isNotFound()
        ).andDo(result -> {
            WebResponse<TransactionResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void getTransactionPacketSuccess() throws Exception {
        setArea();
        setCourier();
        setPacket("PK0000000001", "BBB", LocalDateTime.now(), 0);
        setPacket("PK0000000002", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000003", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000004", "BBB", LocalDateTime.now(), 2);
        setPacket("PK0000000005", "BBB", LocalDateTime.now(), 2);

        mockMvc.perform(
                get("/api/courier/transaction/BBB")
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("COURIER-API-TOKEN", "test")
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

    private void setPacket(String id, Integer status) {
        Courier courier = courierRepository.findByInitial("BBB")
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Courier not Found"));
        Packet packet = new Packet();
        packet.setId(id);
        packet.setCourier(courier);
        packet.setDeliveryCourier("BBB");
        packet.setSellerId("sellerid");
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

    private MockMultipartFile file = new MockMultipartFile("file", "test.jpg", "image/jpeg", "content".getBytes());
    private String data = "{\"pickUpCourier\": \"BBB\", \"sellerId\": \"\", \"packetAreaCode\": \"AAA\", \"pricePacket\": 150, \"shippingCost\": 10, \"isPaidCash\": 0, \"isReturnPacket\": 0}";
}
