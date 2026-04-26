package br.com.rpg.modelo;

/**
 * Guerreiro — especialista em combate corpo a corpo.
 * Alta vida e defesa, ataque físico devastador.
 */
public class Guerreiro extends Personagem {

    // ─── Construtor ─────────────────────────────────────────────────────────
    public Guerreiro(String nome) {
        super(nome, 150, 30, 25, 20);
    }

    // ════════════════════════════════════════════════════════════════════════
    //  MÉTODOS ABSTRATOS IMPLEMENTADOS
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Ataque padrão: golpe poderoso com 120% do ataque base.
     */
    @Override
    public void atacar(Personagem alvo) {
        System.out.printf("%n  ⚔️  %s desfere um golpe poderoso em %s!%n", nome, alvo.getNome());
        int dano = (int) (ataque * 1.2);
        boolean morreu = alvo.receberDano(dano);
        if (morreu) {
            ganharExperiencia(50);
        }
    }

    /**
     * Habilidade especial: Investida Furiosa — 250% do ataque. Custo: 20 de mana.
     */
    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        final int CUSTO_MANA = 20;
        System.out.printf("%n  🔥 %s prepara a INVESTIDA FURIOSA!%n", nome);

        if (mana < CUSTO_MANA) {
            System.out.printf("  ❌ %s não tem mana suficiente! (Mana: %d/%d, Custo: %d)%n",
                    nome, mana, manaMaxima, CUSTO_MANA);
            return;
        }

        System.out.println("  ╔═══════════════════════════════════════╗");
        System.out.printf("  ║  💥 INVESTIDA FURIOSA de %-13s║%n", nome + "!");
        System.out.println("  ╚═══════════════════════════════════════╝");
        System.out.printf("  ⚡ %s canaliza toda a sua raiva e avança com força brutal!%n", nome);

        int dano = (int) (ataque * 2.5);
        mana -= CUSTO_MANA;
        boolean morreu = alvo.receberDano(dano);
        System.out.printf("  🔷 Mana restante: %d/%d%n", mana, manaMaxima);

        if (morreu) {
            ganharExperiencia(50);
        }
    }

    @Override
    public String getTipo() {
        return "Guerreiro";
    }
}
