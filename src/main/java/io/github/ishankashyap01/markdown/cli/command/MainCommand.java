package io.github.ishankashyap01.markdown.cli.command;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

/**
 * Represents the main command of the Markdown CLI.
 */
@Command(
    name = "md",
    version = "1.0.0",
    description = "A command line tool for generating markdown syntax",
    subcommands = {ImageCommand.class, LinkCommand.class, TableCommand.class}
)
public class MainCommand
{
    /**
     * This exists because picocli's version shorthand is `-V` for some
     * godforsaken reason
     */
    @Option(
        names = {"-v", "--version"},
        versionHelp = true,
        description = "Print version information"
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
        description = "Show this help message"
    )
    private boolean helpRequested;
}
