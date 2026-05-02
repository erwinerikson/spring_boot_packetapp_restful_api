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
import id.my.apm.spring_boot_restful_api.domain.entity.Seller;
import id.my.apm.spring_boot_restful_api.domain.model.seller_app.LoginSellerAppRequest;
import id.my.apm.spring_boot_restful_api.domain.model.seller_app.TokenSellerResponse;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.SellerRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.security.BCrypt;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class AuthSellerTest {
    
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private CourierRepository courierRepository;

    @BeforeEach
    void setUp() {}

    @AfterEach
    void setDown() {}

    @Test
    void loginFailedSellerNotFound() throws Exception {
        LoginSellerAppRequest request = new LoginSellerAppRequest();
        request.setUsername("test");
        request.setPassword("test");

        mockMvc.perform(
                post("/api/auth/seller/login")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpectAll(
                status().isUnauthorized()
        ).andDo(result -> {
            WebResponse<TokenSellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void loginFailedWrongPassword() throws Exception {
        setArea();
        setCourier();
        setSeller();

        LoginSellerAppRequest request = new LoginSellerAppRequest();
        request.setUsername("seller");
        request.setPassword("salah");

        mockMvc.perform(
                post("/api/auth/seller/login")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpectAll(
                status().isUnauthorized()
        ).andDo(result -> {
            WebResponse<TokenSellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void loginSuccess() throws Exception {
        setArea();
        setCourier();
        setSeller();

        LoginSellerAppRequest request = new LoginSellerAppRequest();
        request.setUsername("seller");
        request.setPassword("test");

        mockMvc.perform(
                post("/api/auth/seller/login")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<TokenSellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertEquals(200, response.getHeader().getStatusCode());
            assertEquals("Success", response.getMessage());
            assertNotNull(response.getData().getToken());
            assertNotNull(response.getData().getExpiredAt());

            Seller sellerDb = sellerRepository.findById("qwerty").orElse(null);
            assertNotNull(sellerDb);
            assertEquals(sellerDb.getToken(), response.getData().getToken());
            assertEquals(sellerDb.getTokenExpiredAt(), response.getData().getExpiredAt());
        });
    }

    @Test
    void logoutFailed() throws Exception {
        mockMvc.perform(
                delete("/api/auth/seller/logout")
                        .accept(MediaType.APPLICATION_JSON)
        ).andExpectAll(
                status().isUnauthorized()
        ).andDo(result -> {
            WebResponse<TokenSellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void logoutSuccess() throws Exception {
        setArea();
        setCourier();
        setSeller();

        mockMvc.perform(
                delete("/api/auth/seller/logout")
                        .accept(MediaType.APPLICATION_JSON)
                        .header("SELLER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<TokenSellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals(200, response.getHeader().getStatusCode());
            assertEquals("Success", response.getMessage());
            assertEquals(null, response.getData());

            Seller sellerDb = sellerRepository.findById("qwerty").orElse(null);
            assertNotNull(sellerDb);
            assertNull(sellerDb.getTokenExpiredAt());
            assertNull(sellerDb.getToken());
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

    private void setSeller() {
        Seller seller = new Seller();
        seller.setId("qwerty");
        seller.setInitCourier("BBB");
        seller.setUsername("seller");
        seller.setPassword(BCrypt.hashpw("test", BCrypt.gensalt()));
        seller.setName("Seller");
        seller.setAddress("Address");
        seller.setPhone("0812345678");
        seller.setSellerAreaCode("AAA");
        seller.setIsActive(1);
        seller.setToken("test");
        seller.setTokenExpiredAt(System.currentTimeMillis() + 10000000L);
        sellerRepository.save(seller);
    }
}
