package com.lucky.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeControllerTest {

	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void getAllEmployees_returnsList() throws Exception {
		mockMvc.perform(get("/employees")).andExpect(status().isOk())
				.andExpect(jsonPath("$.employees", hasSize(greaterThan(0))))
				.andExpect(jsonPath("$.employees[0].first_name", notNullValue()));
	}

	@Test
	void addEmployee_thenAppearsInList() throws Exception {
		Employee e = new Employee("10", "Test", "User", "test.user@example.com", "Intern");

		mockMvc.perform(
				post("/employees").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(e)))
				.andExpect(status().isOk()).andExpect(content().string(containsString("Employee added successfully!")));

		mockMvc.perform(get("/employees")).andExpect(status().isOk())
				.andExpect(jsonPath("$.employees[*].first_name", hasItem("Test")));
	}
}
