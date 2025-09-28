package main.java.commands;
import main.java.SatelliteState;
public interface Command {
	void execute(SatelliteState state);

}
