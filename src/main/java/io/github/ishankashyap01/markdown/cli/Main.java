package io.github.ishankashyap01.markdown.cli;

import io.github.ishankashyap01.markdown.cli.command.MainCommand;
import picocli.CommandLine;

public class Main
{
    public static void main(String[] args)
    {
        int exitCode = new CommandLine(new MainCommand()).execute(args);
        System.exit(exitCode);
    }
}
