package io.github.ishankashyap01.markdown.cli.parser;

import org.junit.jupiter.api.Test;

import io.github.ishankashyap01.markdown.cli.exception.JaggedArrayException;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Scanner;

public class TableParserTest
{
    private TableParser parser;
    private static final String SEPARATOR = ", ";

    @Test
    void generatesTableFromInput()
    {
        String input = "Name, Age\nAlice, 30\nBob, 25\n";
        String[][] expected = {{"Name", "Age"}, {"Alice", "30"}, {"Bob", "25"}};
        parser = new TableParser(new Scanner(input));
        assertArrayEquals(expected, parser.parseTable(SEPARATOR));
    }

    @Test
    void returnsEmptyArrayForEmptyInput()
    {
        parser = new TableParser(new Scanner("  "));
        assertArrayEquals(new String[0][], parser.parseTable(SEPARATOR));
    }

    @Test
    void returnsEmptyArrayForBlankInput()
    {
        parser = new TableParser(new Scanner(""));
        assertArrayEquals(new String[0][], parser.parseTable(SEPARATOR));
    }

    @Test
    void throwsExceptionForJaggedArray()
    {
        String input = "Name, Age, City\nAlice, 30, Paris\nBob, 25\n";
        parser = new TableParser(new Scanner(input));
        assertThrows(JaggedArrayException.class, () -> {
            parser.parseTable(SEPARATOR);
        });
    }
}