package io.github.ishankashyap01.markdown.cli.command;

import java.util.Scanner;
import java.util.concurrent.Callable;

import io.github.ishankashyap01.markdown.MarkdownGenerator;
import io.github.ishankashyap01.markdown.cli.exception.JaggedArrayException;
import io.github.ishankashyap01.markdown.cli.parser.TableParser;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.ExitCode;
import picocli.CommandLine.Option;
import picocli.CommandLine.Spec;
import picocli.CommandLine.Model.CommandSpec;
/**
 * Command for Markdown's table syntax
 */
@Command(
    name = "table",
    aliases = "t",
    description = "Command for Markdown's table syntax"
)
public class TableCommand implements Callable<Integer> 
{
    @Spec
    private CommandSpec spec;

    @Option(
        names = {"-s", "--separator"},
        defaultValue = ", ",
        description = "Sets the token that separates each cell from the other"
    )
    private String separator;

    @Override
    public Integer call()
    {
        try
        {
            System.out.print("Enter your table where each cell is separated by:");
            System.out.println("\"" + separator + "\"");
            TableParser parser = new TableParser(new Scanner(System.in));
            String[][] input = parser.parseTable(separator);
            System.out.println(MarkdownGenerator.generateTable(input));
            return ExitCode.OK;
        }
        catch(JaggedArrayException j)
        {
            CommandLine cmd = spec.commandLine();
            cmd.getErr().println(
                cmd.getColorScheme().errorText("Jagged arrays are not allowed!")
            );
            return ExitCode.USAGE;
        }
    }
}