package io.github.ishankashyap01.markdown.cli.command;

import io.github.ishankashyap01.markdown.MarkdownGenerator;
import picocli.CommandLine.Command;
/**
 * Command for markdown's link syntax
 */
import picocli.CommandLine.Parameters;
@Command(
    name = "link",
    aliases = "l",
    description = "Command for markdown's link syntax"
)
public class LinkCommand implements Runnable
{
    @Parameters(
        index = "0",
        description = "text that will be displayed"
    )
    private String text;

    @Parameters(
        index = "1",
        description = "link or path to the resource"
    )
    private String link;

    @Override
    public void run()
    {
        String markdown = MarkdownGenerator.generateLink(text, link);
        System.out.println(markdown);
    }
}