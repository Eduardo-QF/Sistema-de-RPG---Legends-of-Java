# ⚔️ Legends of Java — Sistema de RPG em Java

Projeto de exercício de **Programação Orientada a Objetos (POO)** desenvolvido em Java, simulando um RPG com classes de personagens, batalhas e torneio eliminatório.

---

## 📋 Sobre o Projeto

"Legends of Java" é um sistema de RPG de console que aplica os principais conceitos de POO:

- Classes Abstratas e Métodos Abstratos
- Herança e Sobrescrita de Métodos (`@Override`)
- Polimorfismo com `ArrayList<Personagem>`
- Encapsulamento com atributos `protected`/`private`
- Sistema de combate, experiência e evolução de nível

---

## 🗂️ Estrutura de Pacotes

```
src/
└── br/
    └── com/
        └── rpg/
            ├── modelo/
            │   ├── Personagem.java     ← Classe abstrata base
            │   ├── Guerreiro.java      ← Especialista em corpo a corpo
            │   ├── Mago.java           ← Mestre das artes arcanas
            │   └── Arqueiro.java       ← Mestre do arco e da flecha
            ├── sistema/
            │   └── Arena.java          ← Sistema de batalhas e torneio
            └── principal/
                └── JogoRPG.java        ← Classe principal (método main)
```

---

## 🧙 Classes de Personagens

### Personagem (abstrata)
Classe base com atributos comuns e comportamentos compartilhados.

| Atributo      | Tipo   | Descrição                          |
|---------------|--------|------------------------------------|
| `nome`        | String | Nome do personagem                 |
| `nivel`       | int    | Nível atual (começa em 1)          |
| `vida`        | int    | Pontos de vida atuais              |
| `vidaMaxima`  | int    | Limite máximo de vida              |
| `mana`        | int    | Pontos de mana atuais              |
| `manaMaxima`  | int    | Limite máximo de mana              |
| `ataque`      | int    | Poder de ataque base               |
| `defesa`      | int    | Redução de dano recebido           |
| `experiencia` | int    | XP acumulado (100 = level up)      |

**Métodos abstratos** (implementados em cada subclasse):
- `atacar(Personagem alvo)`
- `usarHabilidadeEspecial(Personagem alvo)`
- `getTipo()`

---

### ⚔️ Guerreiro
> Alta vida e defesa. Especialista em dano físico.

| Atributo  | Valor |
|-----------|-------|
| Vida      | 150   |
| Mana      | 30    |
| Ataque    | 25    |
| Defesa    | 20    |

| Habilidade           | Dano          | Custo   |
|----------------------|---------------|---------|
| Ataque básico        | ataque × 1.2  | —       |
| Investida Furiosa    | ataque × 2.5  | 20 mana |

---

### 🔮 Mago
> Baixa vida, mas altíssimo poder mágico e grande reserva de mana.

| Atributo  | Valor |
|-----------|-------|
| Vida      | 80    |
| Mana      | 120   |
| Ataque    | 30    |
| Defesa    | 8     |

| Habilidade           | Dano          | Custo   |
|----------------------|---------------|---------|
| Bola de Fogo         | ataque × 1.5  | 10 mana |
| Meteoro Arcano       | ataque × 3.0  | 40 mana |

**Método exclusivo:** `regenerarMana(int quantidade)`

---

### 🏹 Arqueiro
> Atributos equilibrados com recurso adicional: flechas.

| Atributo  | Valor |
|-----------|-------|
| Vida      | 100   |
| Mana      | 50    |
| Ataque    | 28    |
| Defesa    | 12    |
| Flechas   | 30    |

| Habilidade           | Dano             | Custo              |
|----------------------|------------------|--------------------|
| Flecha Certeira      | ataque × 1.3     | 1 flecha           |
| Chuva de Flechas     | ataque × 2.0 × 3 | 15 mana + 5 flechas|

**Método exclusivo:** `recarregarFlechas(int quantidade)`

---

## ⚙️ Mecânicas do Jogo

### Cálculo de Dano
```
dano real = dano bruto - (defesa / 2)
mínimo de 1 ponto de dano por ataque
```

### Sistema de Experiência
- Cada inimigo derrotado concede **+50 XP**
- Ao atingir **100 XP**, o personagem sobe de nível automaticamente

### Level Up
Ao subir de nível, o personagem recebe os seguintes bônus:

| Atributo   | Bônus por nível |
|------------|-----------------|
| Vida Máx.  | +20             |
| Mana Máx.  | +10             |
| Ataque     | +5              |
| Defesa     | +3              |

Vida e mana são **restauradas ao máximo** no level up.

---

## 🏟️ Sistema de Arena

### Batalha Individual (`batalhar`)
- Combate **turno a turno**: p1 ataca → p2 ataca → exibe status → repete
- Primeiro a chegar em 0 de vida é derrotado
- O vencedor é retornado pelo método

### Torneio Eliminatório (`torneio`)
- Requer **mínimo de 2 participantes**
- A cada rodada, os dois primeiros da lista batalham
- O perdedor é **eliminado**
- O vencedor é **curado completamente** antes da próxima rodada
- O último sobrevivente é declarado **Campeão**

---

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 11 ou superior instalado
- Variável de ambiente `JAVA_HOME` configurada

### Compilação

```bash
# A partir da raiz do projeto
mkdir -p out
find src -name "*.java" | xargs javac -d out
```

Ou no Windows:
```cmd
mkdir out
javac -d out src\br\com\rpg\modelo\*.java src\br\com\rpg\sistema\*.java src\br\com\rpg\principal\*.java
```

### Execução

```bash
java -cp out br.com.rpg.principal.JogoRPG
```

---

## 📺 Cenários Demonstrados no `main`

O método `main` da classe `JogoRPG` executa os seguintes cenários em sequência:

1. **Criação de Personagens** — instancia Guerreiro, Mago e Arqueiro
2. **Polimorfismo** — percorre `ArrayList<Personagem>` e exibe status de todos
3. **Habilidades Especiais** — cada herói usa sua habilidade num alvo de treino
4. **Métodos Exclusivos** — demonstra `regenerarMana()` e `recarregarFlechas()`
5. **Sistema de Experiência** — distribui XP e provoca level ups
6. **Batalha Individual** — duelo entre Conan (Guerreiro) e Merlin (Mago)
7. **Torneio Final** — Aragorn, Voldemort, Katniss e Kratos disputam o campeonato

---

## 🎓 Conceitos de POO Aplicados

| Conceito           | Onde é aplicado                                                  |
|--------------------|------------------------------------------------------------------|
| Classe Abstrata    | `Personagem` — não pode ser instanciada diretamente             |
| Métodos Abstratos  | `atacar()`, `usarHabilidadeEspecial()`, `getTipo()`             |
| Herança            | `Guerreiro`, `Mago`, `Arqueiro` estendem `Personagem`           |
| `@Override`        | Todos os métodos abstratos nas subclasses                        |
| Polimorfismo       | `ArrayList<Personagem>` com objetos de tipos diferentes          |
| Encapsulamento     | Atributos `protected` (base) e `private` (`flechas` no Arqueiro)|
| Construtores       | Cada classe chama `super(...)` com seus atributos específicos    |

---

## 📦 Dependências

Nenhuma dependência externa. O projeto usa apenas a biblioteca padrão do Java (`java.util.ArrayList`).

---

*Que seu código seja limpo e suas batalhas épicas!* ⚔️🛡️🏹
