//////package com.tsp.tsp_genetic.controller;
//////
//////public class HomeControllerTest {
//////
//////}
////
//package com.tsp.tsp_genetic.controller;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.test.web.servlet.MockMvc;
//
//@WebMvcTest(HomeController.class)
//public class HomeControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Test
//    public void testIndexPageLoads() throws Exception {
//        mockMvc.perform(get("/"))
//               .andExpect(status().isOk())
//               .andExpect(view().name("index"))
//               .andExpect(content().string(org.hamcrest.Matchers.containsString("Traveling Salesman Problem")));
//    }
//}
