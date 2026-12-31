package io.github.ishankashyap01.markdown.cli.command;

import picocli.CommandLine.Command;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Option;
import picocli.CommandLine.ParameterException;
import picocli.CommandLine.Spec;

import java.util.concurrent.Callable;

/**
 * Represents the main command of the Markdown CLI.
 */
@Command(
    name = "md",
    version = "0.0.1",
    description = "A command line tool for generating markdown syntax",
    subcommandsRepeatable = false
)
public class MainCommand implements Callable<Integer>
{
    /**
     * This exists because picocli's version shorthand is `-V` for some
     * godforsaken reason
     */
    @Option(
        names = {"-v", "--version"},
        versionHelp = true,
        description = "Print version information and exit."
    )
    private boolean versionRequested;
    /**
     * This exists because adding the above with the mixins options turned
     * on was generating an ugly warning on using `-v` and showing up two flags
     * on help (--version, -V and -v instead of merging them)
     */
    @Option(
        names = {"-h", "--help"},
        usageHelp = true,
        description = "Show this help message and exit."
    )
    private boolean helpRequested;

    @Spec
    private CommandSpec spec;

    @Override
    public Integer call()
    {
        throw new ParameterException(
            spec.commandLine(),
            "Missing required subcommand"
        );
    }
}
