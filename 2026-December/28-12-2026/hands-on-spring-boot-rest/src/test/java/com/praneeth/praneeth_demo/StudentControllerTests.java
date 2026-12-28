package com.praneeth.praneeth_demo;

import com.praneeth.praneeth_demo.model.Student;
import com.praneeth.praneeth_demo.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
class StudentControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    private Student ravi;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();
        ravi = studentRepository.save(new Student("CS101", "Ravi", "Java", 82.5));
    }

    private String json(String rollNo, String name, String course, double marks) {
        return """
                {"rollNo": "%s", "name": "%s", "course": "%s", "marks": %s}
                """.formatted(rollNo, name, course, marks);
    }

    @Test
    void addStudent() throws Exception {
        mockMvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON)
                        .content(json("CS102", "Kiran", "SQL", 75)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Kiran"));
    }

    @Test
    void addStudentWithWrongData() throws Exception {
        mockMvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON)
                        .content(json("CS102", "", "SQL", 120)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").value("name is required"))
                .andExpect(jsonPath("$.marks").value("marks cannot be more than 100"));
    }

    @Test
    void addStudentWithSameRollNo() throws Exception {
        mockMvc.perform(post("/students").contentType(MediaType.APPLICATION_JSON)
                        .content(json("CS101", "Kiran", "SQL", 75)))
                .andExpect(status().isConflict());
    }

    @Test
    void getStudentsByCourse() throws Exception {
        studentRepository.save(new Student("CS102", "Kiran", "SQL", 75.0));

        mockMvc.perform(get("/students"))
                .andExpect(jsonPath("$.length()").value(2));
        mockMvc.perform(get("/students").param("course", "java"))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].rollNo").value("CS101"));
    }

    @Test
    void updateStudent() throws Exception {
        mockMvc.perform(put("/students/" + ravi.getId()).contentType(MediaType.APPLICATION_JSON)
                        .content(json("CS101", "Ravi", "Python", 91)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.course").value("Python"))
                .andExpect(jsonPath("$.marks").value(91.0));
    }

    @Test
    void deleteStudent() throws Exception {
        mockMvc.perform(delete("/students/" + ravi.getId()))
                .andExpect(status().isOk());
        mockMvc.perform(get("/students/" + ravi.getId()))
                .andExpect(status().isNotFound());
    }
}
