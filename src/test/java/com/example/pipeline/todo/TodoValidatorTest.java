package com.example.pipeline.todo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class TodoValidatorTest {

    private final TodoValidator validator = new TodoValidator();

    @Test
    void validTitleIsAccepted() {
        assertThat(validator.validateTitle("Buy milk")).isEqualTo("Buy milk");
    }

    @Test
    void titleIsTrimmed() {
        assertThat(validator.validateTitle("  Buy milk  ")).isEqualTo("Buy milk");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void blankOrMissingTitleIsRejected(String title) {
        assertThatThrownBy(() -> validator.validateTitle(title))
                .isInstanceOf(InvalidTodoException.class)
                .hasMessageContaining("blank");
    }

    @Test
    void titleOfExactlyMaxLengthIsAccepted() {
        String title = "a".repeat(TodoValidator.MAX_TITLE_LENGTH);
        assertThat(validator.validateTitle(title)).hasSize(TodoValidator.MAX_TITLE_LENGTH);
    }

    @Test
    void titleOneCharacterTooLongIsRejected() {
        String title = "a".repeat(TodoValidator.MAX_TITLE_LENGTH + 1);
        assertThatThrownBy(() -> validator.validateTitle(title))
                .isInstanceOf(InvalidTodoException.class)
                .hasMessageContaining("at most");
    }
}
