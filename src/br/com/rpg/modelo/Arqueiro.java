package br.com.rpg.modelo;

/**
 * Arqueiro — mestre do arco e da flecha.
 * Atributos equilibrados e recurso adicional: flechas.
 */
public class Arqueiro extends Personagem {

    // Atributo exclusivo da classe
    private int flechas;

    // ─── Construtor ─────────────────────────────────────────────────────────
    public Arqueiro(String nome) {
        super(nome, 100, 50, 28, 12);
        this.flechas = 30;
    }

    // ════════════════════════════════════════════════════════════════════════
    //  MÉTODOS ABSTRATOS IMPLEMENTADOS
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Ataque padrão: disparo certeiro com 130% do ataque. Consome 1 flecha.
     */
    @Override
    public void atacar(Personagem alvo) {
        System.out.printf("%n  🏹 %s mira em %s...%n", nome, alvo.getNome());

        if (flechas <= 0) {
            System.out.printf("  ❌ %s ficou sem flechas! Usando a aljava como porrete... (dano base: %d)%n",
                    nome, ataque / 2);
            alvo.receberDano(ataque / 2);
            return;
        }

        System.out.printf("  🎯 %s dispara uma flecha certeira!%n", nome);
        int dano = (int) (ataque * 1.3);
        flechas--;
        boolean morreu = alvo.receberDano(dano);
        System.out.printf("  🪶 Flechas restantes: %d%n", flechas);

        if (morreu) {
            ganharExperiencia(50);
        }
    }

    /**
     * Habilidade especial: Chuva de Flechas — 3x 200% do ataque.
     * Custo: 15 de mana e 5 flechas.
     */
    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        final int CUSTO_MANA    = 15;
        final int CUSTO_FLECHAS = 5;
        System.out.printf("%n  🌧️  %s prepara a CHUVA DE FLECHAS!%n", nome);

        if (mana < CUSTO_MANA) {
            System.out.printf("  ❌ %s não tem mana suficiente! (Mana: %d/%d, Custo: %d)%n",
                    nome, mana, manaMaxima, CUSTO_MANA);
            return;
        }
        if (flechas < CUSTO_FLECHAS) {
            System.out.printf("  ❌ %s não tem flechas suficientes! (Flechas: %d, Custo: %d)%n",
                    nome, flechas, CUSTO_FLECHAS);
            return;
        }

        System.out.println("  ╔════════════════════════════════════════╗");
        System.out.printf("  ║  🏹 CHUVA DE FLECHAS de %-14s║%n", nome + "!");
        System.out.println("  ╚════════════════════════════════════════╝");
        System.out.printf("  🌩️  O céu escurece enquanto %s solta uma saraivada de flechas!%n", nome);

        mana    -= CUSTO_MANA;
        flechas -= CUSTO_FLECHAS;

        // 3 ataques consecutivos
        boolean morreu = false;
        for (int i = 1; i <= 3 && !morreu; i++) {
            System.out.printf("  ➡️  Ataque %d: ", i);
            int dano = (int) (ataque * 2.0);
            morreu = alvo.receberDano(dano);
        }

        System.out.printf("  🔷 Mana restante: %d/%d | Flechas: %d%n", mana, manaMaxima, flechas);

        if (morreu) {
            ganharExperiencia(50);
        }
    }

    @Override
    public String getTipo() {
        return "Arqueiro";
    }

    // ════════════════════════════════════════════════════════════════════════
    //  MÉTODO EXCLUSIVO DO ARQUEIRO
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Recarrega o estoque de flechas.
     *
     * @param quantidade número de flechas a adicionar
     */
    public void recarregarFlechas(int quantidade) {
        int flechasAntes = flechas;
        flechas += quantidade;
        System.out.printf("  🪶 %s recarregou flechas! Flechas: %d → %d%n",
                nome, flechasAntes, flechas);
    }

    public int getFlechas() {
        return flechas;
    }
}
