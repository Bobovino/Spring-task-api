// src/test/java/com/portfolio/task_api/TaskControllerTest.java
package com.portfolio.task_api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portfolio.task_api.model.Task;
import com.portfolio.task_api.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TaskControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private TaskRepository taskRepository;

	@Autowired
	private ObjectMapper objectMapper;

	@BeforeEach
	void setup() {
		taskRepository.deleteAll();
	}

	@Test
	void testGetTasksReturnsOk() throws Exception {
		mockMvc.perform(get("/api/tasks"))
				.andExpect(status().isOk());
	}

	@Test
	void testCreateTaskReturnsCreated() throws Exception {
		Task task = new Task(null, "Test", "Desc", false);
		mockMvc.perform(post("/api/tasks")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(task)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.title").value("Test"));
	}

	@Test
	void testGetTaskByIdReturnsOk() throws Exception {
		Task saved = taskRepository.save(new Task(null, "Test", "Desc", false));
		mockMvc.perform(get("/api/tasks/" + saved.getId()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("Test"));
	}

	@Test
	void testGetTaskByIdReturnsNotFound() throws Exception {
		mockMvc.perform(get("/api/tasks/9999"))
				.andExpect(status().isNotFound());
	}

	@Test
	void testUpdateTaskReturnsOk() throws Exception {
		Task saved = taskRepository.save(new Task(null, "Alt", "Desc", false));
		Task update = new Task(null, "Neu", "Desc2", true);
		mockMvc.perform(put("/api/tasks/" + saved.getId())
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(update)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("Neu"))
				.andExpect(jsonPath("$.completed").value(true));
	}

	@Test
	void testDeleteTaskReturnsNoContent() throws Exception {
		Task saved = taskRepository.save(new Task(null, "Test", "Desc", false));
		mockMvc.perform(delete("/api/tasks/" + saved.getId()))
				.andExpect(status().isNoContent());
		assertThat(taskRepository.existsById(saved.getId())).isFalse();
	}

	@Test
	void testDeleteTaskReturnsNotFound() throws Exception {
		mockMvc.perform(delete("/api/tasks/9999"))
				.andExpect(status().isNotFound());
	}
}
