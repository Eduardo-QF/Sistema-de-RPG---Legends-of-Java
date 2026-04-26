package br.com.rpg.modelo;

/**
 * Mago — mestre das artes arcanas.
 * Baixa vida e defesa, mas alto poder mágico e grande reserva de mana.
 */
public class Mago extends Personagem {

    // ─── Construtor ─────────────────────────────────────────────────────────
    public Mago(String nome) {
        super(nome, 80, 120, 30, 8);
    }

    // ════════════════════════════════════════════════════════════════════════
    //  MÉTODOS ABSTRATOS IMPLEMENTADOS
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Ataque padrão: bola de fogo com 150% do ataque. Custo: 10 de mana.
     */
    @Override
    public void atacar(Personagem alvo) {
        final int CUSTO_MANA = 10;
        System.out.printf("%n  🔮 %s lança uma bola de fogo em %s!%n", nome, alvo.getNome());

        if (mana < CUSTO_MANA) {
            System.out.printf("  ❌ %s não tem mana suficiente para lançar magia! (Mana: %d/%d)%n",
                    nome, mana, manaMaxima);
            System.out.printf("  🥊 %s parte para o soco mágico fraco... (dano base: %d)%n", nome, ataque / 2);
            alvo.receberDano(ataque / 2);
            return;
        }

        int dano = (int) (ataque * 1.5);
        mana -= CUSTO_MANA;
        boolean morreu = alvo.receberDano(dano);
        System.out.printf("  🔷 Mana restante: %d/%d%n", mana, manaMaxima);

        if (morreu) {
            ganharExperiencia(50);
        }
    }

    /**
     * Habilidade especial: Meteoro Arcano — 300% do ataque. Custo: 40 de mana.
     */
    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        final int CUSTO_MANA = 40;
        System.out.printf("%n  🌠 %s invoca o METEORO ARCANO!%n", nome);

        if (mana < CUSTO_MANA) {
            System.out.printf("  ❌ %s não tem mana suficiente! (Mana: %d/%d, Custo: %d)%n",
                    nome, mana, manaMaxima, CUSTO_MANA);
            return;
        }

        System.out.println("  ╔════════════════════════════════════════╗");
        System.out.printf("  ║  ☄️  METEORO ARCANO de %-16s║%n", nome + "!");
        System.out.println("  ╚════════════════════════════════════════╝");
        System.out.printf("  🌌 Os céus se partem! Um meteoro de energia pura cai sobre %s!%n", alvo.getNome());

        int dano = (int) (ataque * 3.0);
        mana -= CUSTO_MANA;
        boolean morreu = alvo.receberDano(dano);
        System.out.printf("  🔷 Mana restante: %d/%d%n", mana, manaMaxima);

        if (morreu) {
            ganharExperiencia(50);
        }
    }

    @Override
    public String getTipo() {
        return "Mago";
    }

    // ════════════════════════════════════════════════════════════════════════
    //  MÉTODO EXCLUSIVO DO MAGO
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Método exclusivo: restaura mana (não excede manaMaxima).
     *
     * @param quantidade pontos de mana a restaurar
     */
    public void regenerarMana(int quantidade) {
        int manaAntes = mana;
        mana = Math.min(mana + quantidade, manaMaxima);
        System.out.printf("  🔵 %s meditou e regenerou mana! Mana: %d → %d/%d%n",
                nome, manaAntes, mana, manaMaxima);
    }
}
