package io.github.ishankashyap01.markdown.cli.command;

import io.github.ishankashyap01.markdown.MarkdownGenerator;
import picocli.CommandLine.Command;
import picocli.CommandLine.Parameters;
/**
 * Command for markdown's image syntax
 */
@Command(
    name = "img",
    aliases = "i",
    description = "Command for markdown's image syntax"
)
public class ImageCommand implements Runnable
{
    @Parameters(
        index = "0",
        description = "text that shows up if image could not be displayed"
    )
    private String alt;

    @Parameters(
        index = "1",
        description = "link or path to the image"
    )
    private String link;

    @Override
    public void run()
    {
        String markdown = MarkdownGenerator.generateImage(alt, link);
        System.out.println(markdown);
    }
}
