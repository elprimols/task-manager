package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TasksTest {

    @Test
    void shouldMatchSimpleTask() {
        SimpleTask task = new SimpleTask(5, "Позвонить родителям");

        assertTrue(task.matches("родителям"));
    }

    @Test
    void shouldNotMatchSimpleTask() {
        SimpleTask task = new SimpleTask(5, "Позвонить родителям");

        assertFalse(task.matches("магазин"));
    }

    @Test
    void shouldMatchEpicFirstSubtask() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        assertTrue(epic.matches("Молоко"));
    }

    @Test
    void shouldMatchEpicLastSubtask() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        assertTrue(epic.matches("Хлеб"));
    }

    @Test
    void shouldNotMatchEpic() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        assertFalse(epic.matches("Сыр"));
    }

    @Test
    void shouldNotMatchEmptyEpic() {
        Epic epic = new Epic(55, new String[0]);

        assertFalse(epic.matches("Молоко"));
    }

    @Test
    void shouldMatchMeetingByTopic() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        assertTrue(meeting.matches("Выкатка"));
    }

    @Test
    void shouldMatchMeetingByProject() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        assertTrue(meeting.matches("НетоБанка"));
    }

    @Test
    void shouldNotMatchMeeting() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        assertFalse(meeting.matches("магазин"));
    }

    @Test
    void shouldNotMatchMeetingByStart() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        assertFalse(meeting.matches("вторник"));
    }

    @Test
    void shouldGetId() {
        Task task = new Task(5);

        assertEquals(5, task.getId());
    }

    @Test
    void shouldNotMatchBaseTask() {
        Task task = new Task(5);

        assertFalse(task.matches("Задача"));
    }

    @Test
    void shouldGetSimpleTaskTitle() {
        SimpleTask task = new SimpleTask(5, "Позвонить родителям");

        assertEquals("Позвонить родителям", task.getTitle());
    }

    @Test
    void shouldGetEpicSubtasks() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        assertArrayEquals(subtasks, epic.getSubtasks());
    }

    @Test
    void shouldGetMeetingFields() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        assertEquals("Выкатка 3й версии приложения", meeting.getTopic());
        assertEquals("Приложение НетоБанка", meeting.getProject());
        assertEquals("Во вторник после обеда", meeting.getStart());
    }

    @Test
    void shouldEqualSameObject() {
        Task task = new Task(5);

        assertEquals(task, task);
    }

    @Test
    void shouldNotEqualNull() {
        Task task = new Task(5);

        assertFalse(task.equals(null));
    }

    @Test
    void shouldNotEqualDifferentClass() {
        Task task = new Task(5);
        SimpleTask simpleTask = new SimpleTask(5, "Задача");

        assertNotEquals(task, simpleTask);
    }

    @Test
    void shouldEqualTasksWithSameId() {
        Task first = new Task(5);
        Task second = new Task(5);

        assertEquals(first, second);
    }

    @Test
    void shouldNotEqualTasksWithDifferentId() {
        Task first = new Task(5);
        Task second = new Task(6);

        assertNotEquals(first, second);
    }

    @Test
    void shouldHaveSameHashCode() {
        Task first = new Task(5);
        Task second = new Task(5);

        assertEquals(first.hashCode(), second.hashCode());
    }
}