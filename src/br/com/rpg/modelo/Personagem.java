package br.com.rpg.modelo;

/**
 * Classe abstrata base para todos os personagens do RPG "Legends of Java".
 * Define atributos e comportamentos comuns, além de métodos abstratos
 * que cada subclasse deve implementar de forma única.
 */
public abstract class Personagem {

    // ─── Atributos protegidos (acessíveis nas subclasses) ───────────────────
    protected String nome;
    protected int    nivel;
    protected int    vida;
    protected int    vidaMaxima;
    protected int    mana;
    protected int    manaMaxima;
    protected int    ataque;
    protected int    defesa;
    protected int    experiencia;

    // ─── Construtor ─────────────────────────────────────────────────────────
    public Personagem(String nome, int vida, int mana, int ataque, int defesa) {
        this.nome        = nome;
        this.vida        = vida;
        this.vidaMaxima  = vida;
        this.mana        = mana;
        this.manaMaxima  = mana;
        this.ataque      = ataque;
        this.defesa      = defesa;
        this.nivel       = 1;
        this.experiencia = 0;
    }

    // ════════════════════════════════════════════════════════════════════════
    //  MÉTODOS CONCRETOS
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Exibe todas as informações do personagem de forma formatada.
     */
    public void exibirStatus() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.printf("║  %-35s║%n", " " + getTipo().toUpperCase() + " — " + nome);
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf("║  %-15s %20s║%n", "Nível:", nivel);
        System.out.printf("║  %-15s %20s║%n", "Vida:",  vida + " / " + vidaMaxima);
        System.out.printf("║  %-15s %20s║%n", "Mana:",  mana + " / " + manaMaxima);
        System.out.printf("║  %-15s %20s║%n", "Ataque:", ataque);
        System.out.printf("║  %-15s %20s║%n", "Defesa:", defesa);
        System.out.printf("║  %-15s %20s║%n", "Experiência:", experiencia + " / 100");
        System.out.println("╚══════════════════════════════════════╝");
    }

    /**
     * Calcula e aplica o dano recebido considerando a defesa.
     * Fórmula: dano real = dano - (defesa / 2)
     *
     * @param dano valor bruto do dano recebido
     * @return true se o personagem morreu após o dano
     */
    public boolean receberDano(int dano) {
        int danoReal = Math.max(1, dano - (defesa / 2)); // mínimo de 1 de dano
        vida = Math.max(0, vida - danoReal);
        System.out.printf("  💥 %s recebeu %d de dano real (-%d pela defesa). Vida restante: %d/%d%n",
                nome, danoReal, (dano - danoReal), vida, vidaMaxima);
        if (!estaVivo()) {
            System.out.printf("  💀 %s foi derrotado!%n", nome);
            return true;
        }
        return false;
    }

    /**
     * Restaura vida do personagem (não pode exceder vidaMaxima).
     *
     * @param quantidade pontos de vida a restaurar
     */
    public void curar(int quantidade) {
        int vidaAntes = vida;
        vida = Math.min(vida + quantidade, vidaMaxima);
        System.out.printf("  💚 %s foi curado! Vida: %d → %d/%d%n",
                nome, vidaAntes, vida, vidaMaxima);
    }

    /**
     * Adiciona experiência e verifica se houve level up.
     *
     * @param exp quantidade de experiência ganha
     */
    public void ganharExperiencia(int exp) {
        experiencia += exp;
        System.out.printf("  ⭐ %s ganhou %d de experiência! (%d/100)%n", nome, exp, experiencia);
        if (experiencia >= 100) {
            subirNivel();
        }
    }

    /**
     * Sobe um nível, melhora atributos e restaura vida e mana ao máximo.
     */
    public void subirNivel() {
        nivel++;
        vidaMaxima  += 20;
        manaMaxima  += 10;
        ataque      += 5;
        defesa      += 3;
        vida         = vidaMaxima;
        mana         = manaMaxima;
        experiencia  = 0;

        System.out.println();
        System.out.println("  ✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨");
        System.out.printf("  🎉 LEVEL UP! %s agora é nível %d!%n", nome, nivel);
        System.out.printf("     Vida Máx: %d | Mana Máx: %d | Ataque: %d | Defesa: %d%n",
                vidaMaxima, manaMaxima, ataque, defesa);
        System.out.println("  ✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨✨");
        System.out.println();
    }

    /**
     * Verifica se o personagem ainda está vivo.
     *
     * @return true se vida > 0
     */
    public boolean estaVivo() {
        return vida > 0;
    }

    // ════════════════════════════════════════════════════════════════════════
    //  MÉTODOS ABSTRATOS (cada subclasse implementa à sua maneira)
    // ════════════════════════════════════════════════════════════════════════

    /** Realiza um ataque normal no alvo. */
    public abstract void atacar(Personagem alvo);

    /** Usa a habilidade especial exclusiva da classe no alvo. */
    public abstract void usarHabilidadeEspecial(Personagem alvo);

    /** Retorna o tipo/classe do personagem. */
    public abstract String getTipo();

    // ════════════════════════════════════════════════════════════════════════
    //  GETTERS E SETTERS
    // ════════════════════════════════════════════════════════════════════════

    public String getNome()        { return nome; }
    public int    getNivel()       { return nivel; }
    public int    getVida()        { return vida; }
    public int    getVidaMaxima()  { return vidaMaxima; }
    public int    getMana()        { return mana; }
    public int    getManaMaxima()  { return manaMaxima; }
    public int    getAtaque()      { return ataque; }
    public int    getDefesa()      { return defesa; }
    public int    getExperiencia() { return experiencia; }

    // Setters protegidos para subclasses controlarem recursos
    protected void setVida(int vida)         { this.vida = Math.max(0, Math.min(vida, vidaMaxima)); }
    protected void setMana(int mana)         { this.mana = Math.max(0, Math.min(mana, manaMaxima)); }
    protected void setExperiencia(int exp)   { this.experiencia = exp; }

    /**
     * Cura o personagem completamente (vida e mana ao máximo).
     * Usado pelo sistema de arena após vitórias no torneio.
     */
    public void curarCompletamente() {
        vida = vidaMaxima;
        mana = manaMaxima;
        System.out.printf("  💊 %s foi completamente restaurado! Vida: %d/%d | Mana: %d/%d%n",
                nome, vida, vidaMaxima, mana, manaMaxima);
    }
}
