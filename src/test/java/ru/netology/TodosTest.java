package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TodosTest {

    SimpleTask simpleTask = new SimpleTask(
            5, "Позвонить родителям"
    );

    Epic epic = new Epic(
            55, new String[]{"Молоко", "Яйца", "Хлеб"}
    );

    Meeting meeting = new Meeting(
            555,
            "Выкатка 3й версии приложения",
            "Приложение НетоБанка",
            "Во вторник после обеда"
    );

    @Test
    void shouldFindAllWhenEmpty() {
        Todos todos = new Todos();

        Task[] expected = {};
        Task[] actual = todos.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldAddOneTask() {
        Todos todos = new Todos();

        todos.add(simpleTask);

        Task[] expected = {simpleTask};
        Task[] actual = todos.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldAddThreeTasksOfDifferentType() {
        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindSimpleTask() {
        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask};
        Task[] actual = todos.search("родителям");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindEpic() {
        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {epic};
        Task[] actual = todos.search("Хлеб");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindMeeting() {
        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {meeting};
        Task[] actual = todos.search("НетоБанка");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindSeveralTasks() {
        Todos todos = new Todos();

        SimpleTask task = new SimpleTask(
                6, "Купить Молоко"
        );

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);
        todos.add(task);

        Task[] expected = {epic, task};
        Task[] actual = todos.search("Молоко");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindNothing() {
        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {};
        Task[] actual = todos.search("Самолёт");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldSearchWhenEmpty() {
        Todos todos = new Todos();

        Task[] expected = {};
        Task[] actual = todos.search("Молоко");

        assertArrayEquals(expected, actual);
    }
}