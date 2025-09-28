package main.java.commands;
import main.java.SatelliteState;
public class DeactivatePanelsCommand implements Command{
	@Override
    public void execute(SatelliteState state) {
        state.setSolarPanels("Inactive");
        System.out.println("Solar panels deactivated.");
    }
}
