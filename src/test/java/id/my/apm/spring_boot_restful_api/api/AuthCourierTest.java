package id.my.apm.spring_boot_restful_api.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Area;
import id.my.apm.spring_boot_restful_api.domain.entity.Courier;
import id.my.apm.spring_boot_restful_api.domain.model.courier_app.LoginCourierAppRequest;
import id.my.apm.spring_boot_restful_api.domain.model.courier_app.TokenCourierResponse;
import id.my.apm.spring_boot_restful_api.domain.model.users.LoginUserRequest;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.security.BCrypt;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class AuthCourierTest {
    
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CourierRepository courierRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        courierRepository.deleteAll();
    }

    @AfterEach
    void setDown() {
        courierRepository.deleteAll();
    }

    @Test
    void loginFailedCourierNotFound() throws Exception {
        LoginCourierAppRequest request = new LoginCourierAppRequest();
        request.setUsername("test");
        request.setPassword("test");

        mockMvc.perform(
                post("/api/auth/courier/login")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpectAll(
                status().isUnauthorized()
        ).andDo(result -> {
            WebResponse<TokenCourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void loginFailedWrongPassword() throws Exception {
        setArea();
        setCourier();

        LoginUserRequest request = new LoginUserRequest();
        request.setUsername("test");
        request.setPassword("salah");

        mockMvc.perform(
                post("/api/auth/courier/login")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpectAll(
                status().isUnauthorized()
        ).andDo(result -> {
            WebResponse<TokenCourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void loginSuccess() throws Exception {
        setArea();
        setCourier();

        LoginUserRequest request = new LoginUserRequest();
        request.setUsername("courier");
        request.setPassword("test");

        mockMvc.perform(
                post("/api/auth/courier/login")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<TokenCourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertEquals(200, response.getHeader().getStatusCode());
            assertEquals("Success", response.getMessage());
            assertNotNull(response.getData().getToken());
            assertNotNull(response.getData().getExpiredAt());

            Courier courierDb = courierRepository.findById("BBB").orElse(null);
            assertNotNull(courierDb);
            assertEquals(courierDb.getToken(), response.getData().getToken());
            assertEquals(courierDb.getTokenExpiredAt(), response.getData().getExpiredAt());
        });
    }

    @Test
    void logoutFailed() throws Exception {
        mockMvc.perform(
                delete("/api/auth/courier/logout")
                        .accept(MediaType.APPLICATION_JSON)
        ).andExpectAll(
                status().isUnauthorized()
        ).andDo(result -> {
            WebResponse<TokenCourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void logoutSuccess() throws Exception {
        setArea();
        setCourier();

        mockMvc.perform(
                delete("/api/auth/courier/logout")
                        .accept(MediaType.APPLICATION_JSON)
                        .header("COURIER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<TokenCourierResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals(200, response.getHeader().getStatusCode());
            //assertEquals("Success", response.getMessage());
            assertEquals(null, response.getData());

            Courier courierDb = courierRepository.findById("BBB").orElse(null);
            assertNotNull(courierDb);
            assertNull(courierDb.getTokenExpiredAt());
            assertNull(courierDb.getToken());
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
        courier.setPassword(BCrypt.hashpw("test", BCrypt.gensalt()));
        courier.setName("Courier");
        courier.setAddress("Address");
        courier.setPhone("0812345678");
        courier.setCourierAreaCode("AAA");
        courier.setIsActive(1);
        courier.setToken("test");
        courier.setTokenExpiredAt(System.currentTimeMillis() + 10000000L);
        courierRepository.save(courier);
    }
}
