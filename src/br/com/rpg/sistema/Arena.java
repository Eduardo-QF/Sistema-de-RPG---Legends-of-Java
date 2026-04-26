package br.com.rpg.sistema;

import br.com.rpg.modelo.Personagem;
import java.util.ArrayList;

/**
 * Arena — sistema de batalhas do RPG "Legends of Java".
 * Gerencia duelos individuais e torneios eliminatórios.
 */
public class Arena {

    // ════════════════════════════════════════════════════════════════════════
    //  BATALHA INDIVIDUAL
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Simula uma batalha completa entre dois personagens, turno a turno.
     *
     * @param p1 primeiro combatente
     * @param p2 segundo combatente
     * @return o personagem vencedor
     */
    public Personagem batalhar(Personagem p1, Personagem p2) {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.printf("║  ⚔️  BATALHA: %-15s  VS  %-11s  ║%n",
                p1.getNome(), p2.getNome());
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.printf("  [%s] %s  vs  %s [%s]%n",
                p1.getTipo(), p1.getNome(), p2.getNome(), p2.getTipo());
        System.out.println("  Que a batalha comece!\n");

        int turno = 1;

        while (p1.estaVivo() && p2.estaVivo()) {
            System.out.printf("─────────────── TURNO %d ──────────────────────────%n", turno++);

            // Turno de p1
            p1.atacar(p2);
            if (!p2.estaVivo()) break;

            // Turno de p2
            p2.atacar(p1);
            if (!p1.estaVivo()) break;

            // Exibe status resumido ao final do turno
            System.out.printf("%n  📊 Status: %s [❤️ %d/%d]  |  %s [❤️ %d/%d]%n%n",
                    p1.getNome(), p1.getVida(), p1.getVidaMaxima(),
                    p2.getNome(), p2.getVida(), p2.getVidaMaxima());
        }

        // Determina o vencedor
        Personagem vencedor = p1.estaVivo() ? p1 : p2;
        Personagem perdedor = p1.estaVivo() ? p2 : p1;

        System.out.println();
        System.out.println("  ══════════════════════════════════════════════════");
        System.out.printf("  🏆 %s (%s) venceu a batalha!%n", vencedor.getNome(), vencedor.getTipo());
        System.out.printf("  💀 %s foi derrotado.%n", perdedor.getNome());
        System.out.println("  ══════════════════════════════════════════════════");
        System.out.println();

        return vencedor;
    }

    // ════════════════════════════════════════════════════════════════════════
    //  TORNEIO ELIMINATÓRIO
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Organiza um torneio eliminatório com os participantes fornecidos.
     * A cada rodada, os dois primeiros da lista batalham e o perdedor é eliminado.
     *
     * @param participantes lista de personagens que entram no torneio
     * @return o campeão do torneio
     */
    public Personagem torneio(ArrayList<Personagem> participantes) {
        // Validação
        if (participantes == null || participantes.size() < 2) {
            System.out.println("❌ O torneio precisa de pelo menos 2 participantes!");
            return null;
        }

        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║         🏟️   TORNEIO LEGENDS OF JAVA   🏟️            ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf("║  Participantes inscritos: %-26d║%n", participantes.size());
        for (Personagem p : participantes) {
            System.out.printf("║   • %-48s║%n", p.getNome() + " (" + p.getTipo() + ")");
        }
        System.out.println("╚══════════════════════════════════════════════════════╝");

        int rodada = 1;

        // Loop enquanto houver mais de 1 participante
        while (participantes.size() > 1) {
            System.out.printf("%n  ════════ RODADA %d ════════%n", rodada++);

            Personagem p1 = participantes.get(0);
            Personagem p2 = participantes.get(1);

            Personagem vencedor = batalhar(p1, p2);
            Personagem perdedor = (vencedor == p1) ? p2 : p1;

            // Remove o perdedor e cura o vencedor completamente
            participantes.remove(perdedor);
            System.out.printf("%n  💊 Curando o vencedor para a próxima rodada...%n");
            vencedor.curarCompletamente();
        }

        Personagem campeao = participantes.get(0);

        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║              👑  CAMPEÃO DO TORNEIO  👑              ║");
        System.out.printf("║         %-44s║%n", campeao.getNome() + " — " + campeao.getTipo());
        System.out.println("║      Parabéns ao grande vencedor de Legends of Java! ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");

        return campeao;
    }
}
