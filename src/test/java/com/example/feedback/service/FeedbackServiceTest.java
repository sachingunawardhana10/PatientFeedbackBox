package com.example.feedback.service;

import com.example.feedback.model.Feedback;
import com.example.feedback.repository.FeedbackRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FeedbackServiceTest {

    @Mock
    private FeedbackRepository repository;

    @InjectMocks
    private FeedbackService service;

    private Feedback newFeedback(String name, String message){
        Feedback feedback = new Feedback();
        feedback.setName(name);
        feedback.setMessage(message);
        return feedback;
    }

    @Test
    void addSetsCreatedAtAndSavesFeedback(){
        Feedback input = newFeedback("Amaya", "Thank you for the crae");
        when(repository.save(any(Feedback.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Feedback saved = service.add(input);

        assertNotNull(saved.getCreatedAt());
        assertEquals("Amaya",saved.getName());
        verify(repository).save(input);
    }

    @Test
    void addClearsAnyIdSoMongoCreatedANewDocument(){
        Feedback input = newFeedback("Amaya", "Thank you for the care");
        input.setId("old-id");
        when(repository.save(any(Feedback.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Feedback saved = service.add(input);

        assertNull(saved.getId());
    }

    @Test
    void getAllReturnFeedbackFromRepository(){
        when(repository.findAllByOrderByCreatedAtDesc())
                .thenReturn(List.of(newFeedback("Kasun", "Friendly nurses")));

        List<Feedback> result = service.getAll();

        assertEquals(1, result.size());
        assertEquals("Kasun",result.get(0).getName());
    }
}
