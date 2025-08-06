package com.example.demo.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Skeleton template for a controller test using MockMvc.
 *
 * You can use annotations from JUnit 5 such as @ParameterizedTest, @ValueSauce,
 * @CsvSource and @MethodSource for your test data.
 *
 * Example usage of mockMvc for a GET request
 * mockMvc.perform(get("/path-to-your-endpoint").param("your-query-param", param-value))
 *                 .andExpect(status().whateverStatusCodeYouExpect())
 *                 .andExpect(content().string("string-you-expect-in-response")).
 *                 .andExpect(jsonPath("$.jsonField").value("json-value-you-expect"));
 */
@SpringBootTest
@AutoConfigureMockMvc
class DemoControllerTest {
    @Autowired
    private MockMvc mockMvc;

    // Basic functionality tests
    @Test
    void testNormalWord() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/remove?inputString=eloquent"))
                .andExpect(status().isOk())
                .andExpect(content().string("loquen"));
    }

    @Test
    void testAnotherNormalWord() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/remove?inputString=country"))
                .andExpect(status().isOk())
                .andExpect(content().string("ountr"));
    }

    @Test
    void testShortWord() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/remove?inputString=person"))
                .andExpect(status().isOk())
                .andExpect(content().string("erso"));
    }
	
    @Test
    void testThreeCharacterString() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/remove?inputString=xyz"))
                .andExpect(status().isOk())
                .andExpect(content().string("y"));
    }

	// Edge case tests
    @Test
    void testTwoCharacterString() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/remove?inputString=ab"))
                .andExpect(status().isOk())
                .andExpect(content().string(""));
    }

    @Test
    void testOneCharacterString() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/remove?inputString=a"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testEmptyString() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/remove?inputString="))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testNullInput() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/remove"))
                .andExpect(status().isBadRequest());
    }

	   // Special characters and numbers tests
    @Test
    void testStringWithNumbersAndSpecialChars() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/remove?inputString=123%25qwerty+"))
                .andExpect(status().isOk())
                .andExpect(content().string("23%qwerty"));
    }
}
