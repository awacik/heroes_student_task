package programs;

import com.battle.heroes.army.Army;
import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.PrintBattleLog;
import com.battle.heroes.army.programs.SimulateBattle;

import java.util.Comparator;
import java.util.PriorityQueue;

public class SimulateBattleImpl implements SimulateBattle {
    private PrintBattleLog printBattleLog;

    private boolean hasAliveUnits(Army army) {
        for (Unit unit : army.getUnits()) {
            if (unit.isAlive()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void simulate(Army playerArmy, Army computerArmy) throws InterruptedException {
        Comparator<Unit> attackOrder = Comparator.comparingInt(Unit::getBaseAttack).reversed();

        while (hasAliveUnits(playerArmy) && hasAliveUnits(computerArmy)) {
            PriorityQueue<Unit> playerQueue = new PriorityQueue<>(attackOrder);
            PriorityQueue<Unit> computerQueue = new PriorityQueue<>(attackOrder);
            int attacksThisRound = 0;

            for (Unit unit : playerArmy.getUnits()) {
                if (unit.isAlive()) {
                    playerQueue.add(unit);
                }
            }

            for (Unit unit : computerArmy.getUnits()) {
                if (unit.isAlive()) {
                    computerQueue.add(unit);
                }
            }

            while (!playerQueue.isEmpty() || !computerQueue.isEmpty()) {
                if (!playerQueue.isEmpty()) {
                    Unit attacker = playerQueue.poll();
                    if (attacker.isAlive() && hasAliveUnits(computerArmy)) {
                        Unit target = attacker.getProgram().attack();
                        if (target != null) {
                            printBattleLog.printBattleLog(attacker, target);
                            attacksThisRound++;
                        }
                    }
                }

                if (!computerQueue.isEmpty()) {
                    Unit attacker = computerQueue.poll();
                    if (attacker.isAlive() && hasAliveUnits(playerArmy)) {
                        Unit target = attacker.getProgram().attack();
                        if (target != null) {
                            printBattleLog.printBattleLog(attacker, target);
                            attacksThisRound++;
                        }
                    }
                }
            }

            if (attacksThisRound == 0) {
                break;
            }
        }
    }
}
