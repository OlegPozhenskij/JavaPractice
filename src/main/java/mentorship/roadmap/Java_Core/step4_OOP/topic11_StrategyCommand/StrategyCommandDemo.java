package mentorship.roadmap.Java_Core.step4_OOP.topic11_StrategyCommand;

public class StrategyCommandDemo {
    public static void main(String[] args) {
        if (args.length > 0) CommandProcessor.doCommand(args[0]);
        else System.out.println("Вы не вписали команду!");
    }
}
