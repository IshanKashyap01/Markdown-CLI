package io.github.ishankashyap01.markdown.cli.parser;

import java.util.LinkedList;
import java.util.Scanner;

import io.github.ishankashyap01.markdown.cli.exception.JaggedArrayException;
/**
 * Parses the user input into a table
 * TableParser
 */
class TableParser
{
    private final Scanner scanner;

    public TableParser(Scanner scanner)
    {
        this.scanner = scanner;
    }
    /**
     * Reads and parses the input into a 2d array
     * @param separator token that separates cell items
     * @return A 2d string matrix representing the table
     * @throws {@link JaggedArrayException} if a row is not the same size as
     * the header
     */
    String[][] parseTable(String separator)
    {
        return null;
    }
}