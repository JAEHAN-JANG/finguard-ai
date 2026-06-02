package ai.finguard.api;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import ai.finguard.service.ReviewService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ReviewController.class)
class GlobalExceptionHandlerTest {
  private final MockMvc mockMvc;

  @MockBean
  private ReviewService reviewService;

  @Autowired
  GlobalExceptionHandlerTest(MockMvc mockMvc) {
    this.mockMvc = mockMvc;
  }

  @Test
  void validationErrorDoesNotEchoSensitiveDocumentText() throws Exception {
    mockMvc.perform(post("/api/reviews")
            .contentType("application/json")
            .content("{\"title\":\"Sensitive\",\"text\":\"\"}"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.message", containsString("text")))
        .andExpect(jsonPath("$.message", not(containsString("Sensitive"))));
  }

  @Test
  void invalidReviewIdReturnsControlledClientMessage() throws Exception {
    mockMvc.perform(get("/api/reviews/not-a-uuid"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.message").value("Request path or query parameter has an invalid format."));
  }
}
