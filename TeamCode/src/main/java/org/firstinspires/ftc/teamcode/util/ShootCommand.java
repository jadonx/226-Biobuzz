package org.firstinspires.ftc.teamcode.util;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.EndCondition;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;

import org.firstinspires.ftc.teamcode.robot.subsystem.Intake;
import org.firstinspires.ftc.teamcode.robot.subsystem.Shooter;
import org.firstinspires.ftc.teamcode.robot.subsystem.Turret;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ShootCommand implements Command {
    enum ShotState {
        SPIN_UP,
        FIRING,
        RELOADING,
        SPIN_DOWN
    }
    
    private final Shooter shooter;
    private final Turret turret;
    private final Intake intake;
    
    private ShotState shotState;
    private long stateEntranceTimeStamp;
    
    public ShootCommand(Shooter s, Turret t, Intake i) {
        this.shooter = s;
        this.turret = t;
        this.intake = i;
    }
    
    @Override
    public void start() {
        setState(ShotState.SPIN_UP);
        Scheduler.schedule(shooter.runShooter());
    }
    
    private void setState(ShotState newState) {
        stateEntranceTimeStamp = System.nanoTime();
        shotState = newState;
    }
    
    private double millisecondsInState() {
        return (System.nanoTime() - stateEntranceTimeStamp) * 1e-6;
    }
    
    @Override
    public void execute() {
        if (shotState == ShotState.SPIN_UP) {
            if ((shooter.atTargetRPM()
                && turret.atTargetAngle()
                && !turret.isWrapping())
                || millisecondsInState() > 2500) {
                
                Scheduler.schedule(
                    intake.transfer()
                );
                
                setState(ShotState.FIRING);
            }
            
        } else if (shotState == ShotState.FIRING) {
            if (turret.isWrapping()) {
                Scheduler.schedule(
                    intake.stop()
                );
                
                setState(ShotState.RELOADING);
            }
            
            if (millisecondsInState() > 900) {
                setState(ShotState.SPIN_DOWN);
            }
            
        } else if (shotState == ShotState.RELOADING) {
            if (!turret.isWrapping()) {
                Scheduler.schedule(
                    intake.transfer()
                );
                
                setState(ShotState.FIRING);
            }
        }
    }
    
    @Override
    public boolean done() {
        return shotState == ShotState.SPIN_DOWN;
    }
    
    @Override
    public void end(EndCondition endCondition) {
        Scheduler.schedule(
            intake.stop(),
            shooter.stopShooter()
        );
    }
    
    @Override
    public Set<Object> requirements() {
        return new HashSet<>(Arrays.asList(shooter, turret, intake));
    }
    
    @Override
    public int priority() {
        return 0;
    }
    
    @Override
    public InterruptedBehavior interruptedBehavior() {
        return InterruptedBehavior.END;
    }
    
    @Override
    public BlockedBehavior blockedBehavior() {
        return BlockedBehavior.CANCEL;
    }
    
    @Override
    public ConflictBehavior conflictBehavior() {
        return ConflictBehavior.OVERRIDE;
    }
}