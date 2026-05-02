package id.my.apm.spring_boot_restful_api.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import id.my.apm.spring_boot_restful_api.domain.WebResponse;
import id.my.apm.spring_boot_restful_api.domain.entity.Area;
import id.my.apm.spring_boot_restful_api.domain.entity.User;
import id.my.apm.spring_boot_restful_api.domain.model.areas.AreaResponse;
import id.my.apm.spring_boot_restful_api.domain.model.areas.CreateAreaRequest;
import id.my.apm.spring_boot_restful_api.domain.model.areas.UpdateAreaRequest;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.AreaRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.repository.UserRepository;
import id.my.apm.spring_boot_restful_api.infrastructure.security.BCrypt;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class AreaTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        areaRepository.deleteAll();
        userRepository.deleteAll();
    }

    @AfterEach
    void setDown() {
        areaRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void testAreaCreateBadRequest() throws Exception {
        setUser();

        CreateAreaRequest request = new CreateAreaRequest();
        request.setAreaCode("");
        request.setRegion("Region");

        mockMvc.perform(
                post("/api/areas")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isBadRequest()
        ).andDo(result -> {
            WebResponse<AreaResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {
            });

            assertEquals(400, response.getHeader().getStatusCode());
            assertNotNull(response.getMessage());
            assertEquals(null, response.getData());
        });
    }

    @Test
    void testAreaCreateDuplicate() throws Exception {
        setUser();
        setArea();

        CreateAreaRequest request = new CreateAreaRequest();
        request.setAreaCode("AAA");
        request.setRegion("Region");

        mockMvc.perform(
                post("/api/areas")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isBadRequest()
        ).andDo(result -> {
            WebResponse<AreaResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {
            });

            assertNotNull(response.getMessage());
        });
    }

    @Test
    void testAreaCreateSuccess() throws Exception {
        setUser();

        CreateAreaRequest request = new CreateAreaRequest();
        request.setAreaCode("AAA");
        request.setRegion("Region");

        mockMvc.perform(
                post("/api/areas")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<AreaResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<>() {
            });

            assertEquals(201, response.getHeader().getStatusCode());
            assertEquals("Success", response.getMessage());
            assertEquals("AAA", response.getData().getAreaCode());
            assertEquals("Region", response.getData().getRegion());
            assertEquals(1, response.getData().getIsActive());
        });
    }

    @Test
    void getAreaNotFound() throws Exception {
        setUser();
        
        mockMvc.perform(
                get("/api/areas/ZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isNotFound()
        ).andDo(result -> {
            WebResponse<AreaResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<WebResponse<AreaResponse>>() {
            });
            assertNotNull(response.getMessage());
        });
    }

    @Test
    void getAreaSuccess() throws Exception {
        setUser();

        Area area = new Area();
        area.setAreaCode("AAA");
        area.setRegion("Region");
        area.setIsActive(1);
        areaRepository.save(area);

        mockMvc.perform(
                get("/api/areas/AAA")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<AreaResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<WebResponse<AreaResponse>>() {
            });
            assertNotNull(response.getMessage());
            assertEquals(200, response.getHeader().getStatusCode());
            assertEquals(area.getAreaCode(), response.getData().getAreaCode());
            assertEquals(area.getRegion(), response.getData().getRegion());
            assertEquals(1, response.getData().getIsActive());
        });
    }

    @Test
    void updateAreaBadRequest() throws Exception {
        setUser();
        setArea();

        UpdateAreaRequest request = new UpdateAreaRequest();
        request.setRegion("New Region");
        request.setIsActive(0);

        mockMvc.perform(
                put("/api/areas/ZZZZ")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isBadRequest()
        ).andDo(result -> {
            WebResponse<AreaResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<WebResponse<AreaResponse>>() {
            });
            assertNotNull(response.getMessage());
            assertEquals(400, response.getHeader().getStatusCode());

            Area areaDB = areaRepository.findById("AAA").orElse(null);
            assertNotNull(areaDB);
            assertEquals(areaDB.getRegion(), "Region");
            assertEquals(areaDB.getIsActive(), 1);
        });
    }

    @Test
    void updateAreaSuccess() throws Exception {
        setUser();
        setArea();

        UpdateAreaRequest request = new UpdateAreaRequest();
        request.setRegion("New Region");
        request.setIsActive(0);

        mockMvc.perform(
                put("/api/areas/AAA")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
                        .header("USER-API-TOKEN", "test")
        ).andExpectAll(
                status().isOk()
        ).andDo(result -> {
            WebResponse<AreaResponse> response = objectMapper.readValue(result.getResponse().getContentAsString(), new TypeReference<WebResponse<AreaResponse>>() {
            });
            assertNotNull(response.getMessage());
            assertEquals(200, response.getHeader().getStatusCode());
            assertEquals("AAA", response.getData().getAreaCode());

            Area areaDB = areaRepository.findById("AAA").orElse(null);
            assertNotNull(areaDB);
            assertEquals(areaDB.getRegion(), "New Region");
            assertEquals(areaDB.getIsActive(), 0);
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
}
