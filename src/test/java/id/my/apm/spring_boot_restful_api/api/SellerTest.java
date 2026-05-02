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
import id.my.apm.spring_boot_restful_api.domain.entity.Seller;
import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.CreateSellerRequest;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.SellerResponse;
import id.my.apm.spring_boot_restful_api.domain.model.sellers.UpdateSellerRequest;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.CourierRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.SellerRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.UserRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.security.BCrypt;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class SellerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private CourierRepository courierRepository;

    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        sellerRepository.deleteAll();
        courierRepository.deleteAll();
        areaRepository.deleteAll();
        userRepository.deleteAll();
    }

    @AfterEach
    void setDown() {
        sellerRepository.deleteAll();
        courierRepository.deleteAll();
        areaRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void testSellerCreateBadRequest() throws Exception {
        setUser();
        setArea();
        setCourier();
        setSeller();

        CreateSellerRequest request = createSeller("");

        mockMvc.perform(
                post("/api/sellers")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isBadRequest()
        ).andDo(result -> {
            WebResponse<SellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void testSellerCreateBadUsernameRequest() throws Exception {
        setUser();
        setArea();
        setCourier();
        setSeller();

        CreateSellerRequest request = createSeller("seller");

        mockMvc.perform(
                post("/api/sellers")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isBadRequest()
        ).andDo(result -> {
            WebResponse<SellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void testSellerCreateSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();

        CreateSellerRequest request = createSeller("seller");

        mockMvc.perform(
                post("/api/sellers")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<SellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals("BBB", response.getData().getInitCourier());
            assertEquals("Seller", response.getData().getName());

            Seller sellerDB = sellerRepository.findFirstByUsername("seller");
            assertNotNull(sellerDB);
            assertEquals(sellerDB.getName(), "Seller");
            assertEquals(sellerDB.getIsActive(), 1);
        });
    }

    @Test
    void getCourierNotFound() throws Exception {
        setUser();
        setArea();
        setCourier();
        setSeller();

        mockMvc.perform(
                get("/api/seller/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isNotFound()
        ).andDo(result -> {
            WebResponse<SellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void getCourierSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();
        setSeller();

        mockMvc.perform(
                get("/api/seller/qwerty")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<SellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals("BBB", response.getData().getInitCourier());
            assertEquals("Seller", response.getData().getName());

            Seller sellerDB = sellerRepository.findFirstByUsername("seller");
            assertNotNull(sellerDB);
            assertEquals(sellerDB.getName(), "Seller");
            assertEquals(sellerDB.getIsActive(), 1);
        });
    }

    @Test
    void updateCourierNotFound() throws Exception {
        setUser();
        setArea();
        setCourier();
        setSeller();

        UpdateSellerRequest request = new UpdateSellerRequest();
        request.setName("New Seller");
        request.setIsActive(0);

        mockMvc.perform(
                put("/api/sellers/ZZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isNotFound()
        ).andDo(result -> {
            WebResponse<SellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void updateCourierSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();
        setSeller();

        UpdateSellerRequest request = new UpdateSellerRequest();
        request.setName("New Seller");
        request.setIsActive(0);

        mockMvc.perform(
                put("/api/sellers/qwerty")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<SellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals("BBB", response.getData().getInitCourier());
            assertEquals("New Seller", response.getData().getName());

            Seller sellerDB = sellerRepository.findFirstByUsername("seller");
            assertNotNull(sellerDB);
            assertEquals(sellerDB.getName(), "New Seller");
            assertEquals(sellerDB.getIsActive(), 0);
        });
    }

    @Test
    void deleteCourierNotFound() throws Exception {
        setUser();
        setArea();
        setCourier();
        setSeller();

        mockMvc.perform(
                delete("/api/sellers/ZZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isNotFound()
        ).andDo(result -> {
            WebResponse<SellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void deleteCourierSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();
        setSeller();

        mockMvc.perform(
                delete("/api/sellers/qwerty")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<SellerResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals(response.getHeader().getStatusCode(), 204);

            Seller sellerDB = sellerRepository.findFirstByUsername("seller");
            assertNull(sellerDB);
        });
    }

    @Test
    void getSearchAllSellerSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();
        setSeller();

        Seller seller = new Seller();
        seller.setId("qwerty1");
        seller.setInitCourier("BBB");
        seller.setUsername("seller1");
        seller.setPassword("test");
        seller.setName("Seller1");
        seller.setAddress("Semarang");
        seller.setPhone("0812345678");
        seller.setSellerAreaCode("AAA");
        seller.setIsActive(1);
        sellerRepository.save(seller);

        Seller seller1 = new Seller();
        seller1.setId("qwerty2");
        seller1.setInitCourier("BBB");
        seller1.setUsername("seller2");
        seller1.setPassword("test");
        seller1.setName("Sella");
        seller1.setAddress("Semarang");
        seller1.setPhone("0812345678");
        seller1.setSellerAreaCode("AAA");
        seller1.setIsActive(1);
        sellerRepository.save(seller1);

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("initCourier", "");
        params.add("name", "");
        params.add("address", "");
        params.add("phone", "");
        params.add("sellerAreaCode", "");
        params.add("page", "0");
        params.add("size", "200");

        mockMvc.perform(
                get("/api/sellers")
                        .queryParams(params)
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<List<SellerResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals("BBB", response.getData().get(0).getInitCourier());
            assertEquals("Semarang", response.getData().get(2).getAddress());
            assertEquals(3, response.getData().size());
        });
    }

    @Test
    void getSearchNameAndAddressSellerSuccess() throws Exception {
        setUser();
        setArea();
        setCourier();
        setSeller();

        Seller seller = new Seller();
        seller.setId("qwerty1");
        seller.setInitCourier("BBB");
        seller.setUsername("seller1");
        seller.setPassword("test");
        seller.setName("Seller1");
        seller.setAddress("Semarang");
        seller.setPhone("0812345678");
        seller.setSellerAreaCode("AAA");
        seller.setIsActive(1);
        sellerRepository.save(seller);

        Seller seller1 = new Seller();
        seller1.setId("qwerty2");
        seller1.setInitCourier("BBB");
        seller1.setUsername("seller2");
        seller1.setPassword("test");
        seller1.setName("Sella");
        seller1.setAddress("Semarang");
        seller1.setPhone("0812345678");
        seller1.setSellerAreaCode("AAA");
        seller1.setIsActive(1);
        sellerRepository.save(seller1);

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("initCourier", "");
        params.add("name", "seller");
        params.add("address", "semarang");
        params.add("phone", "");
        params.add("sellerAreaCode", "");
        params.add("page", "0");
        params.add("size", "200");

        mockMvc.perform(
                get("/api/sellers")
                        .queryParams(params)
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<List<SellerResponse>> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {});

            assertNotNull(response.getMessage());
            assertEquals("BBB", response.getData().get(0).getInitCourier());
            assertEquals("Semarang", response.getData().get(0).getAddress());
            assertEquals(1, response.getData().size());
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

    private void setSeller() {
        Seller seller = new Seller();
        seller.setId("qwerty");
        seller.setInitCourier("BBB");
        seller.setUsername("seller");
        seller.setPassword("test");
        seller.setName("Seller");
        seller.setAddress("Address");
        seller.setPhone("0812345678");
        seller.setSellerAreaCode("AAA");
        seller.setIsActive(1);
        sellerRepository.save(seller);
    }

    private CreateSellerRequest createSeller(String username) {
        CreateSellerRequest request = new CreateSellerRequest();
        request.setInitCourier("BBB");
        request.setUsername(username);
        request.setPassword("test");
        request.setName("Seller");
        request.setAddress("Address");
        request.setPhone("0812345678");
        request.setSellerAreaCode("AAA");
        return request;
    }
}


