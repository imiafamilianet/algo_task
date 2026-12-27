package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SimulateBattleImpl implements SimulateBattle {
    private PrintBattleLog printBattleLog;

    public PrintBattleLog getPrintBattleLog() {
        return printBattleLog;
    }

    public void setPrintBattleLog(PrintBattleLog printBattleLog) {
        this.printBattleLog = printBattleLog;
    }

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        if (playerArmy == null || computerArmy == null) {
            return;
        }

        List<Unit> playerUnits = playerArmy.getUnits();
        List<Unit> computerUnits = computerArmy.getUnits();

        while (hasAliveUnits(playerUnits) && hasAliveUnits(computerUnits)) {
            List<Unit> roundQueue = new ArrayList<>();
            addAliveUnits(roundQueue, playerUnits);
            addAliveUnits(roundQueue, computerUnits);

            roundQueue.sort(Comparator.comparingInt(Unit::getBaseAttack).reversed());

            boolean anyActionInRound = false;

            for (Unit attacker : roundQueue) {
                if (!attacker.isAlive()) {
                    continue;
                }
                if (!hasAliveUnits(playerUnits) || !hasAliveUnits(computerUnits)) {
                    break;
                }

                Unit target = attacker.getProgram().attack();
                if (target != null && target != attacker) {
                    anyActionInRound = true;
                    if (printBattleLog != null) {
                        printBattleLog.printBattleLog(attacker, target);
                    }
                }
            }

            if (!anyActionInRound) {
                break;
            }
        }
    }

    private boolean hasAliveUnits(List<Unit> units) {
        if (units == null) {
            return false;
        }
        for (Unit unit : units) {
            if (unit != null && unit.isAlive()) {
                return true;
            }
        }
        return false;
    }

    private void addAliveUnits(List<Unit> destination, List<Unit> source) {
        if (source == null) {
            return;
        }
        for (Unit unit : source) {
            if (unit != null && unit.isAlive()) {
                destination.add(unit);
            }
        }
    }
}