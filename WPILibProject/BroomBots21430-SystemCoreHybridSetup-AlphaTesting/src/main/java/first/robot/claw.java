package first.robot;

import org.wpilib.command2.sysid.SysIdRoutine.Mechanism;
import org.wpilib.hardware.hal.CANBusMap;
import com.revrobotics.spark.A301;

public class claw{
    private final A301 clawMotor;
    private clawState currentState = clawState.OPEN;
    private double openPosition = -10.75;
    private double closedPosition = -25.125;

    public static enum clawState {
        OPEN,
        CLOSED
    }
    public claw(int motionCoreID){
        clawMotor = new A301(motionCoreID);
    }
    public clawState getClawState(){
        return currentState;
    }
    public void openClaw(){
        currentState = clawState.OPEN;
        clawMotor.setAbsolutePosition(degreesToA301Rotations(openPosition), false);
    }
    public void closeClaw(){
        currentState = clawState.CLOSED;
        clawMotor.setAbsolutePosition(degreesToA301Rotations(closedPosition),false);
    }
    public void setClawState(clawState state){
        switch (state) {
            case OPEN:
                openClaw();
                break;
            default:
                closeClaw();
                break;
        }
    }
    private double degreesToA301Rotations(double degrees){
        return degrees * (1/360.0);
    }


    
}
