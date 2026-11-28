package com.example.delibris.sample

import com.example.delibris.domain.model.BookComment
import kotlin.time.Instant

object MockComments {
    private val commentDatesByBook = mapOf(
        1 to listOf(
            Instant.parse("2025-12-15T04:28:59Z"),
            Instant.parse("2025-08-18T21:04:42Z"),
            Instant.parse("2025-02-24T12:38:00Z"),
            Instant.parse("2025-06-25T20:52:04Z"),
            Instant.parse("2025-02-23T23:21:28Z"),
        ),
        2 to listOf(
            Instant.parse("2026-05-08T15:34:04Z"),
            Instant.parse("2026-04-05T07:49:16Z"),
            Instant.parse("2025-07-27T14:24:13Z"),
            Instant.parse("2026-09-27T05:23:03Z"),
            Instant.parse("2026-10-02T06:48:57Z"),
        ),
        3 to listOf(
            Instant.parse("2026-08-29T06:06:49Z"),
            Instant.parse("2026-01-26T11:01:51Z"),
            Instant.parse("2025-10-11T23:38:16Z"),
            Instant.parse("2026-06-05T03:48:54Z"),
            Instant.parse("2026-09-14T20:26:28Z"),
        ),
        4 to listOf(
            Instant.parse("2026-10-14T20:31:51Z"),
            Instant.parse("2026-06-03T15:17:26Z"),
            Instant.parse("2026-03-25T16:37:37Z"),
            Instant.parse("2026-04-09T13:05:50Z"),
            Instant.parse("2025-10-09T16:20:47Z"),
        ),
        5 to listOf(
            Instant.parse("2026-07-14T14:58:44Z"),
            Instant.parse("2026-01-15T01:42:04Z"),
            Instant.parse("2026-04-18T19:49:24Z"),
            Instant.parse("2026-07-09T19:58:59Z"),
            Instant.parse("2026-09-25T20:58:13Z"),
        ),
        6 to listOf(
            Instant.parse("2026-04-15T20:11:29Z"),
            Instant.parse("2026-07-09T06:19:36Z"),
            Instant.parse("2026-04-24T19:14:38Z"),
            Instant.parse("2026-04-12T09:40:57Z"),
            Instant.parse("2025-09-20T10:08:29Z"),
        ),
        7 to listOf(
            Instant.parse("2025-03-01T13:28:50Z"),
            Instant.parse("2025-04-11T09:36:48Z"),
            Instant.parse("2026-06-29T01:47:00Z"),
            Instant.parse("2026-09-14T17:00:05Z"),
            Instant.parse("2026-01-31T17:38:37Z"),
        ),
        8 to listOf(
            Instant.parse("2026-01-13T22:31:28Z"),
            Instant.parse("2026-08-13T20:40:32Z"),
            Instant.parse("2025-06-09T12:46:49Z"),
            Instant.parse("2025-03-31T20:01:33Z"),
            Instant.parse("2025-10-29T03:38:43Z"),
        ),
        9 to listOf(
            Instant.parse("2025-05-15T12:39:52Z"),
            Instant.parse("2026-09-10T07:25:44Z"),
            Instant.parse("2025-06-08T15:55:27Z"),
            Instant.parse("2025-07-22T15:16:36Z"),
            Instant.parse("2026-03-25T07:24:34Z"),
        ),
        10 to listOf(
            Instant.parse("2026-06-27T16:06:31Z"),
            Instant.parse("2026-07-01T20:08:22Z"),
            Instant.parse("2025-09-05T08:35:26Z"),
            Instant.parse("2025-10-11T06:07:28Z"),
            Instant.parse("2026-10-21T20:35:31Z"),
        ),
        11 to listOf(
            Instant.parse("2026-11-06T02:09:40Z"),
            Instant.parse("2025-11-10T06:57:37Z"),
            Instant.parse("2026-07-16T01:56:43Z"),
            Instant.parse("2025-10-31T10:28:48Z"),
            Instant.parse("2025-01-08T02:34:06Z"),
        ),
        12 to listOf(
            Instant.parse("2026-06-27T19:16:55Z"),
            Instant.parse("2025-04-28T06:14:55Z"),
            Instant.parse("2025-02-18T16:31:16Z"),
            Instant.parse("2026-11-05T14:21:51Z"),
            Instant.parse("2026-06-12T16:18:22Z"),
        ),
        13 to listOf(
            Instant.parse("2026-01-21T05:55:07Z"),
            Instant.parse("2025-07-15T09:01:39Z"),
            Instant.parse("2026-04-03T13:11:36Z"),
            Instant.parse("2026-07-10T02:54:24Z"),
            Instant.parse("2026-03-30T08:42:54Z"),
        ),
        14 to listOf(
            Instant.parse("2026-10-07T05:01:37Z"),
            Instant.parse("2025-08-23T00:41:35Z"),
            Instant.parse("2025-04-19T12:25:57Z"),
            Instant.parse("2026-01-11T20:32:25Z"),
            Instant.parse("2025-03-20T09:44:48Z"),
        ),
        15 to listOf(
            Instant.parse("2026-02-12T12:52:42Z"),
            Instant.parse("2026-04-26T06:58:23Z"),
            Instant.parse("2025-12-21T05:46:33Z"),
            Instant.parse("2026-10-16T03:45:55Z"),
            Instant.parse("2025-03-29T15:20:29Z"),
        ),
    )
    // Opiniões fictícias sobre cada obra; os IDs correspondem aos livros dos mocks.
    private val commentsByBook = mapOf(
        1 to listOf(
            "A indiferença do protagonista me incomodou, mas não consegui parar de pensar nela.",
            "A escrita direta deixa tudo ainda mais perturbador. Gostei muito.",
            "Achei difícil me aproximar do personagem; senti falta de alguma conexão.",
            "O julgamento me fez pensar em como cobramos certas emoções dos outros.",
            "Terminei sem saber o que sentir, e acho que era justamente essa a força do livro.",
        ),
        2 to listOf(
            "A culpa do protagonista torna a leitura angustiante do começo ao fim.",
            "Gostei das conversas sobre moral, mas o ritmo ficou lento em algumas partes.",
            "Raskólnikov me irritou bastante, embora seja um personagem fascinante.",
            "Uma história pesada que vale a pena pela profundidade dos personagens.",
            "Precisei anotar os nomes para acompanhar; mesmo assim, fiquei presa à história.",
        ),
        3 to listOf(
            "Os conflitos entre os irmãos renderam discussões que ficaram comigo por dias.",
            "Adorei a forma como fé e dúvida aparecem nas conversas da família.",
            "O livro exige paciência, e alguns trechos me pareceram longos demais.",
            "Cada irmão enxerga o mundo de um jeito, e isso tornou a leitura rica.",
            "Não foi uma leitura rápida, mas os personagens compensaram o esforço.",
        ),
        4 to listOf(
            "As reflexões sobre o absurdo me fizeram olhar a rotina de outro jeito.",
            "Gostei da proposta, embora tenha precisado reler algumas passagens.",
            "É um livro curto, mas achei as ideias mais difíceis do que esperava.",
            "A imagem de Sísifo ficou na minha cabeça durante dias.",
            "Alguns argumentos não me convenceram, mas renderam boas perguntas.",
        ),
        5 to listOf(
            "A conversa do narrador parece uma confissão que nunca termina de revelar tudo.",
            "Curti o clima de desconforto; parece que o narrador está nos julgando também.",
            "A estrutura de monólogo cansou um pouco minha leitura.",
            "Quanto mais ele fala sobre os outros, mais revela sobre si mesmo.",
            "Não gostei do protagonista, mas achei interessante acompanhar suas contradições.",
        ),
        6 to listOf(
            "As imagens da viagem são tão fortes que fiquei imaginando cada cenário.",
            "A leitura exigiu pesquisa, mas descobrir as referências fez parte da graça.",
            "Gostei mais do início; depois tive dificuldade para manter o ritmo.",
            "Mesmo com uma visão de mundo distante da minha, a obra despertou curiosidade.",
            "Fui devagar e aproveitei mais quando parei para entender cada encontro.",
        ),
        7 to listOf(
            "A raiva de Aquiles movimenta uma história muito mais humana do que imaginei.",
            "Gostei das cenas de batalha, mas o sofrimento dos personagens me marcou mais.",
            "As listas e repetições tornaram algumas partes cansativas para mim.",
            "Interessante ver como honra e perda pesam nas decisões de cada lado.",
            "Demorei a entrar no ritmo, mas o conflito central me prendeu.",
        ),
        8 to listOf(
            "A jornada de volta para casa tem aventuras que parecem não envelhecer.",
            "Penélope foi uma das personagens que mais despertou minha curiosidade.",
            "Gostei dos encontros pelo caminho, embora alguns episódios pareçam se alongar.",
            "Foi divertido acompanhar a astúcia do herói diante de situações impossíveis.",
            "Esperava uma aventura mais direta, mas gostei das histórias dentro da história.",
        ),
        9 to listOf(
            "A honestidade com que o autor revisita sua vida chamou minha atenção.",
            "Algumas reflexões são difíceis, mas gostei de acompanhar suas inquietações.",
            "Por não compartilhar todas as crenças do autor, li com curiosidade e distância.",
            "A mistura de memória e reflexão tornou a leitura diferente do que eu esperava.",
            "Precisei de pausas; é um livro que me pediu mais concentração.",
        ),
        10 to listOf(
            "Gostei de pensar como disciplina e observação aparecem nas estratégias.",
            "Algumas ideias renderam reflexões úteis, mesmo fora do contexto de combate.",
            "Esperava instruções mais detalhadas e achei certas passagens abstratas.",
            "É uma leitura breve, mas prefiro voltar a poucos trechos de cada vez.",
            "O contexto histórico me parece essencial para não interpretar tudo literalmente.",
        ),
        11 to listOf(
            "As disputas entre famílias me prenderam mais do que eu esperava.",
            "Gostei de ver a história por diferentes perspectivas, apesar de tantos nomes.",
            "O ritmo é irregular em alguns capítulos, mas o mundo é envolvente.",
            "Algumas cenas são bem violentas; ainda assim, os personagens me fizeram continuar.",
            "Terminei querendo saber como as alianças vão mudar no próximo volume.",
        ),
        12 to listOf(
            "A viagem de Eneias mistura aventura com o peso de uma missão maior.",
            "Gostei das imagens poéticas, mas precisei pesquisar algumas referências.",
            "A parte sobre Dido me marcou mais do que as cenas de guerra.",
            "Achei o protagonista distante em alguns momentos, embora a jornada seja interessante.",
            "O contexto de Roma ajudou a entender melhor as escolhas da narrativa.",
        ),
        13 to listOf(
            "A reação da família me deixou mais desconfortável que a transformação.",
            "É curto, mas a sensação de isolamento acompanha a leitura inteira.",
            "Queria conhecer mais dos pensamentos da irmã; achei sua mudança interessante.",
            "O absurdo da situação me fez rir no começo e ficar triste depois.",
            "Não me conectei com o estilo, mas a história continua na minha cabeça.",
        ),
        14 to listOf(
            "A relação da família com a seca é dolorosa sem precisar de exageros.",
            "Baleia foi a personagem que mais me emocionou.",
            "A escrita econômica diz muito, embora eu tenha demorado a entrar no ritmo.",
            "Os capítulos parecem carregar o cansaço e a esperança daquela família.",
            "Foi uma leitura difícil pelo tema, mas muito marcante.",
        ),
        15 to listOf(
            "Gostei da ideia de acompanhar uma jornada em busca de propósito.",
            "A linguagem é simples e a leitura passou rápido para mim.",
            "Algumas mensagens me pareceram repetitivas, embora eu entenda o apelo.",
            "Terminei pensando no que significa prestar atenção às próprias escolhas.",
            "Não concordei com tudo, mas gostei do clima de fábula da narrativa.",
        ),
    )

    val comments: List<BookComment> = commentsByBook.flatMap { (bookId, texts) ->
        texts.mapIndexed { index, text ->
            BookComment(
                id = (bookId - 1) * 5 + index + 1,
                bookId = bookId,
                userId = index + 1,
                comment = text,
                dateOfComment = commentDatesByBook.getValue(bookId)[index],
            )
        }
    }
}
