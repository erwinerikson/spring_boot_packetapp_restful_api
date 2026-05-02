package id.my.apm.spring_boot_restful_api.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Area;
import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.CourierResponse;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.CreateCourierRequest;
import id.my.apm.spring_boot_restful_api.domain.model.couriers.UpdateCourierRequest;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.UserRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.security.BCrypt;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class CourierTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private CourierRepository courierRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        courierRepository.deleteAll();
        areaRepository.deleteAll();
        userRepository.deleteAll();
    }

    @AfterEach
    void setDown() {
        courierRepository.deleteAll();
        areaRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void testCourierCreateBadRequest() throws Exception {
        setUser();
        setArea();
        setCourier();

        CreateCourierRequest request = createCourier("", "");

        mockMvc.perform(
                post("/api/couriers")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isBadRequest()
        ).andDo(result -> {
            WebResponse<CourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
        });
    }

    @Test
    void testCourierCreateBadInitialRequest() throws Exception {
        setUser();
        setArea();
        setCourier();

        CreateCourierRequest request = createCourier("BBB", "newcourier");

        mockMvc.perform(
                post("/api/couriers")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isBadRequest()
        ).andDo(result -> {
            WebResponse<CourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
        });
    }

    @Test
    void testCourierCreateBadUsernameRequest() throws Exception {
        setUser();
        setArea();
        setCourier();

        CreateCourierRequest request = createCourier("CCC", "courier");

        mockMvc.perform(
                post("/api/couriers")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isBadRequest()
        ).andDo(result -> {
            WebResponse<CourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
        });
    }

    @Test
    void testCourierCreateSuccess() throws Exception {
        setUser();
        setArea();

        CreateCourierRequest request = createCourier("BBB", "courier");

        mockMvc.perform(
                post("/api/couriers")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<CourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
            assertEquals("BBB", response.getData().getInitial());
            assertEquals("courier", response.getData().getUsername());

            Courier courierDB = courierRepository.findById("BBB").orElse(null);
            assertNotNull(courierDB);
            assertEquals(courierDB.getUsername(), "courier");
            assertEquals(courierDB.getIsActive(), 1);
        });
    }

    @Test
    void getCourierNotFound() throws Exception {
        setUser();

        mockMvc.perform(
                get("/api/courier/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isNotFound()
        ).andDo(result -> {
            WebResponse<CourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
        });
    }

    @Test
    void getCourierSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();

        mockMvc.perform(
                get("/api/courier/BBB")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<CourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
            assertEquals("BBB", response.getData().getInitial());
            assertEquals("courier", response.getData().getUsername());

            Courier courierDB = courierRepository.findById("BBB").orElse(null);
            assertNotNull(courierDB);
            assertEquals(courierDB.getUsername(), "courier");
            assertEquals(courierDB.getIsActive(), 1);
        });
    }

    @Test
    void updateCourierBadRequest() throws Exception {
        setUser();
        setArea();
        setCourier();

        UpdateCourierRequest request = new UpdateCourierRequest();
        request.setName("New Courier");
        request.setIsActive(0);

        mockMvc.perform(
                put("/api/couriers/ZZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isBadRequest()
        ).andDo(result -> {
            WebResponse<CourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
        });
    }

    @Test
    void updateCourierSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();

        UpdateCourierRequest request = new UpdateCourierRequest();
        request.setName("New Courier");
        request.setIsActive(0);

        mockMvc.perform(
                put("/api/couriers/BBB")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<CourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
            assertEquals("BBB", response.getData().getInitial());
            assertEquals("courier", response.getData().getUsername());
            assertEquals("New Courier", response.getData().getName());

            Courier courierDB = courierRepository.findById("BBB").orElse(null);
            assertNotNull(courierDB);
            assertEquals(courierDB.getUsername(), "courier");
            assertEquals(courierDB.getName(), "New Courier");
            assertEquals(courierDB.getIsActive(), 0);
        });
    }

    @Test
    void deleteCourierNotFound() throws Exception {
        setUser();
        setArea();
        setCourier();

        mockMvc.perform(
                delete("/api/couriers/ZZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isNotFound()
        ).andDo(result -> {
            WebResponse<CourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
        });
    }

    @Test
    void deleteCourierSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();

        mockMvc.perform(
                delete("/api/couriers/BBB")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<CourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
            assertEquals(response.getHeader().getStatusCode(), 204);

            Courier courierDB = courierRepository.findById("BBB").orElse(null);
            assertNull(courierDB, "Courier should not exist in the database");
        });
    }

    @Test
    void getSearchAllCourierSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();

        Courier courier = new Courier();
        courier.setInitial("CCC");
        courier.setUsername("courierccc");
        courier.setPassword("test");
        courier.setName("Courierccc");
        courier.setAddress("Address");
        courier.setPhone("0812345678");
        courier.setCourierAreaCode("AAA");
        courier.setIsActive(1);
        courierRepository.save(courier);

        Courier courier1 = new Courier();
        courier1.setInitial("DDD");
        courier1.setUsername("courierddd");
        courier1.setPassword("test");
        courier1.setName("Courierddd");
        courier1.setAddress("Address");
        courier1.setPhone("0812345678");
        courier1.setCourierAreaCode("AAA");
        courier1.setIsActive(1);
        courierRepository.save(courier1);

        mockMvc.perform(
                get("/api/couriers")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<List<CourierResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
            assertEquals("BBB", response.getData().get(0).getInitial());
            assertEquals("DDD", response.getData().get(2).getInitial());
            assertEquals(3, response.getData().size());
        });
    }

    @Test
    void getSearchNameCourierSuccess() throws Exception {
        setUser();
        setArea();
        setCourierMany();

        Courier courier = new Courier();
        courier.setInitial("CCC");
        courier.setUsername("courierccc");
        courier.setPassword("test");
        courier.setName("Courierccc");
        courier.setAddress("Palembang");
        courier.setPhone("0812345678");
        courier.setCourierAreaCode("AAA");
        courier.setIsActive(1);
        courierRepository.save(courier);

        Courier courier1 = new Courier();
        courier1.setInitial("DDD");
        courier1.setUsername("courierddd");
        courier1.setPassword("test");
        courier1.setName("Courierddd");
        courier1.setAddress("Batam");
        courier1.setPhone("0812345678");
        courier1.setCourierAreaCode("AAA");
        courier1.setIsActive(1);
        courierRepository.save(courier1);

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("initial", "");
        params.add("name", "");
        params.add("address", "");
        params.add("phone", "");
        params.add("page", "0");
        params.add("size", "200");

        mockMvc.perform(
                get("/api/couriers")
                    .queryParams(params)
                    .accept(MediaType.APPLICATION_JSON)
                    .contentType(MediaType.APPLICATION_JSON)
                    .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<List<CourierResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});
            
            assertNotNull(response.getMessage());
            assertEquals(102, response.getData().size());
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
        Courier courier = new Courier();
        courier.setInitial("BBB");
        courier.setUsername("courier");
        courier.setPassword("test");
        courier.setName("Courier");
        courier.setAddress("Address");
        courier.setPhone("0812345678");
        courier.setCourierAreaCode("AAA");
        courier.setIsActive(1);
        courierRepository.save(courier);
    }

    private void setCourierMany() {
        for (int index = 0; index < 100; index++) {
            Courier courier = new Courier();
            courier.setInitial("B" + index);
            courier.setUsername("courier" + index);
            courier.setPassword("test");
            courier.setName("Courier");
            courier.setAddress("Address");
            courier.setPhone("0812345678");
            courier.setCourierAreaCode("AAA");
            courier.setIsActive(1);
            courierRepository.save(courier);
        }
    }

    private CreateCourierRequest createCourier(String initial, String username) {
        CreateCourierRequest request = new CreateCourierRequest();
        request.setInitial(initial);
        request.setUsername(username);
        request.setPassword("test");
        request.setName("Courier");
        request.setAddress("Address");
        request.setPhone("0812345678");
        request.setCourierAreaCode("AAA");
        return request;
    }
}
