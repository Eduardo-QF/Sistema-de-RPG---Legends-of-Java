package br.com.rpg.principal;

import br.com.rpg.modelo.*;
import br.com.rpg.sistema.Arena;
import java.util.ArrayList;

/**
 * JogoRPG — classe principal do jogo "Legends of Java".
 * Demonstra todos os conceitos de POO aplicados no sistema:
 * herança, polimorfismo, encapsulamento, classes abstratas.
 */
public class JogoRPG {

    public static void main(String[] args) {

        separador("⚔️  LEGENDS OF JAVA — INÍCIO DO JOGO  ⚔️");

        // ════════════════════════════════════════════════════════════════════
        //  PARTE 1 — CRIAÇÃO DE PERSONAGENS
        // ════════════════════════════════════════════════════════════════════
        separador("1. CRIAÇÃO DE PERSONAGENS");

        Personagem thorin   = new Guerreiro("Thorin");
        Personagem gandalf  = new Mago("Gandalf");
        Personagem legolas  = new Arqueiro("Legolas");

        System.out.println("  Três heróis foram convocados para Legends of Java!");

        // ════════════════════════════════════════════════════════════════════
        //  PARTE 2 — POLIMORFISMO: ArrayList de Personagem
        // ════════════════════════════════════════════════════════════════════
        separador("2. DEMONSTRAÇÃO DE POLIMORFISMO");

        ArrayList<Personagem> herois = new ArrayList<>();
        herois.add(thorin);
        herois.add(gandalf);
        herois.add(legolas);

        System.out.println("  Exibindo status de todos os heróis (via polimorfismo):\n");
        for (Personagem p : herois) {
            p.exibirStatus();   // Mesmo método, comportamento igual — polimorfismo de herança
            System.out.println();
        }

        // ════════════════════════════════════════════════════════════════════
        //  PARTE 3 — TESTE DE HABILIDADES ESPECIAIS
        // ════════════════════════════════════════════════════════════════════
        separador("3. HABILIDADES ESPECIAIS");

        // Criamos um dummy para ser alvo dos testes
        Personagem boneco = new Guerreiro("Boneco de Treino");

        System.out.println("  🎯 Cada herói usará sua habilidade especial no Boneco de Treino:\n");

        thorin.usarHabilidadeEspecial(boneco);
        boneco.curar(999); // restaura para o próximo teste

        gandalf.usarHabilidadeEspecial(boneco);
        boneco.curar(999);

        legolas.usarHabilidadeEspecial(boneco);

        // ─── Métodos exclusivos de subclasses ────────────────────────────
        System.out.println();
        separador("3.1 MÉTODOS EXCLUSIVOS DE SUBCLASSES");

        // Cast explícito necessário para acessar métodos exclusivos
        System.out.println("  [Mago] regenerarMana:");
        Mago    magoRef    = (Mago)    gandalf;
        magoRef.regenerarMana(50);

        System.out.println("\n  [Arqueiro] recarregarFlechas:");
        Arqueiro arqueiroRef = (Arqueiro) legolas;
        arqueiroRef.recarregarFlechas(10);
        System.out.printf("  🪶 Flechas agora: %d%n", arqueiroRef.getFlechas());

        // ════════════════════════════════════════════════════════════════════
        //  PARTE 4 — SISTEMA DE EXPERIÊNCIA E LEVEL UP
        // ════════════════════════════════════════════════════════════════════
        separador("4. SISTEMA DE EXPERIÊNCIA E LEVEL UP");

        System.out.println("  Dando experiência aos heróis para demonstrar o Level Up:\n");

        thorin.ganharExperiencia(60);
        thorin.ganharExperiencia(50); // total 110 → level up!

        gandalf.ganharExperiencia(100); // exato para level up

        legolas.ganharExperiencia(45);
        legolas.ganharExperiencia(30);
        legolas.ganharExperiencia(30); // total 105 → level up!

        // ════════════════════════════════════════════════════════════════════
        //  PARTE 5 — BATALHA INDIVIDUAL
        // ════════════════════════════════════════════════════════════════════
        separador("5. BATALHA INDIVIDUAL");

        // Personagens frescos para não herdar estado dos testes anteriores
        Personagem p1 = new Guerreiro("Conan");
        Personagem p2 = new Mago("Merlin");

        Arena arena = new Arena();
        arena.batalhar(p1, p2);

        // ════════════════════════════════════════════════════════════════════
        //  PARTE 6 — TORNEIO FINAL
        // ════════════════════════════════════════════════════════════════════
        separador("6. TORNEIO FINAL");

        ArrayList<Personagem> participantes = new ArrayList<>();
        participantes.add(new Guerreiro("Aragorn"));
        participantes.add(new Mago("Voldemort"));
        participantes.add(new Arqueiro("Katniss"));
        participantes.add(new Guerreiro("Kratos"));

        Personagem campeao = arena.torneio(participantes);

        System.out.println();
        System.out.println("  Status final do Campeão:");
        campeao.exibirStatus();

        // ════════════════════════════════════════════════════════════════════
        //  FIM
        // ════════════════════════════════════════════════════════════════════
        separador("⚔️  FIM DE LEGENDS OF JAVA  ⚔️");
        System.out.println("  Obrigado por jogar! Que seu código seja limpo e suas batalhas épicas!\n");
    }

    // ─── Utilitário de separador visual ──────────────────────────────────────
    private static void separador(String titulo) {
        int largura = 60;
        System.out.println();
        System.out.println("═".repeat(largura));
        System.out.printf("  %s%n", titulo);
        System.out.println("═".repeat(largura));
    }
}
