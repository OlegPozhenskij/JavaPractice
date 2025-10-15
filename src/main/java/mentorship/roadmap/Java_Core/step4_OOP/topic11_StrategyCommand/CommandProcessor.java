package mentorship.roadmap.Java_Core.step4_OOP.topic11_StrategyCommand;

import mentorship.roadmap.Java_Core.step4_OOP.topic11_StrategyCommand.commands.PauseCommand;
import mentorship.roadmap.Java_Core.step4_OOP.topic11_StrategyCommand.commands.StartCommand;
import mentorship.roadmap.Java_Core.step4_OOP.topic11_StrategyCommand.commands.StopCommand;

import java.util.HashMap;
import java.util.Map;

public class CommandProcessor {
    private static final Map<String, Command> proc = new HashMap<>();

    static {
        proc.put("pause", new PauseCommand());
        proc.put("start", new StartCommand());
        proc.put("stop", new StopCommand());
    }

    public static void doCommand(String command) {
        if (proc.containsKey(command)) proc.get(command).execute();
        else System.out.println("Wrong command!");
    }
}
