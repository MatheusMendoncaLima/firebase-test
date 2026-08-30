package me.texels.firebaseTest.data.museum

import me.texels.firebaseTest.R

object CircuitRepository {

    val circuits = listOf(

        Circuit(
            id = 1,
            name = "Rádio de Cristal",
            year = "1900–1920",
            inventor = "Diversos pioneiros",
            category = "Radiofrequência",
            image = R.drawable.crystal_radio,

            shortDescription =
                "Um dos primeiros receptores de rádio capazes de receber sinais sem uma fonte de alimentação externa.",

            history =
                "O rádio de cristal surgiu durante os primeiros anos do desenvolvimento da radiocomunicação. " +
                        "Seu funcionamento extremamente simples permitiu que muitas pessoas experimentassem a recepção de sinais de rádio.",

            howItWorks =
                "O circuito utiliza uma antena para captar ondas de rádio, um circuito de sintonia para selecionar uma frequência " +
                        "e um detector de cristal para retificar o sinal. Um fone de ouvido converte as pequenas variações elétricas em som.",

            components = listOf(
                "Antena",
                "Bobina",
                "Capacitor variável",
                "Detector de cristal",
                "Fone de ouvido"
            ),

            curiosities = listOf(
                "Pode funcionar sem bateria.",
                "Foi muito utilizado por radioamadores.",
                "O cristal de galena foi um dos detectores utilizados."
            )
        ),

        Circuit(
            id = 2,
            name = "Temporizador 555",
            year = "1972",
            inventor = "Hans R. Camenzind",
            category = "Temporização",
            image = R.drawable.timer_555,

            shortDescription =
                "Um dos circuitos integrados mais conhecidos da história da eletrônica.",

            history =
                "O circuito integrado 555 foi desenvolvido por Hans Camenzind enquanto trabalhava na Signetics. " +
                        "Seu projeto tinha como objetivo criar um temporizador simples, barato e extremamente versátil.",

            howItWorks =
                "Internamente, o 555 possui comparadores, um flip-flop, um transistor de descarga e uma referência de tensão. " +
                        "Dependendo da configuração externa, pode funcionar como temporizador, oscilador ou gerador de pulsos.",

            components = listOf(
                "Circuito integrado 555",
                "Resistores",
                "Capacitores",
                "Fonte de alimentação"
            ),

            curiosities = listOf(
                "O 555 pode funcionar como oscilador.",
                "É utilizado em temporizadores e LEDs piscantes.",
                "Existem milhões de aplicações baseadas nele."
            )
        ),

        Circuit(
            id = 3,
            name = "Circuito Integrado",
            year = "1958–1959",
            inventor = "Jack Kilby e Robert Noyce",
            category = "Microeletrônica",
            image = R.drawable.integrated_circuit,

            shortDescription =
                "A invenção que permitiu colocar vários componentes eletrônicos em uma única peça de material semicondutor.",

            history =
                "No final da década de 1950, Jack Kilby e Robert Noyce desenvolveram, de forma independente, " +
                        "soluções que levariam aos modernos circuitos integrados. Essa tecnologia transformou completamente a eletrônica.",

            howItWorks =
                "Em vez de montar cada transistor, resistor e capacitor individualmente, diversos elementos são fabricados " +
                        "diretamente sobre um pequeno pedaço de material semicondutor.",

            components = listOf(
                "Transistores",
                "Resistores",
                "Capacitores",
                "Semicondutor",
                "Conexões metálicas"
            ),

            curiosities = listOf(
                "Processadores modernos possuem bilhões de transistores.",
                "A tecnologia tornou os computadores muito menores.",
                "Circuitos integrados estão presentes em praticamente todos os dispositivos eletrônicos modernos."
            )
        ),

        Circuit(
            id = 4,
            name = "Amplificador Valvulado",
            year = "1906–1920",
            inventor = "Lee de Forest e outros pioneiros",
            category = "Amplificação",
            image = R.drawable.vacuum_tube,

            shortDescription =
                "Circuitos baseados em válvulas eletrônicas utilizados para amplificar sinais elétricos.",

            history =
                "As válvulas eletrônicas foram fundamentais para o desenvolvimento da eletrônica durante a primeira metade do século XX. " +
                        "Elas foram utilizadas em rádios, televisores, computadores e equipamentos de áudio.",

            howItWorks =
                "Uma válvula controla o fluxo de elétrons dentro de um tubo evacuado. " +
                        "Pequenas variações no sinal de entrada podem controlar uma corrente maior, produzindo amplificação.",

            components = listOf(
                "Válvula eletrônica",
                "Resistores",
                "Capacitores",
                "Transformador",
                "Fonte de alimentação"
            ),

            curiosities = listOf(
                "Os primeiros computadores eletrônicos utilizavam milhares de válvulas.",
                "Válvulas produzem bastante calor.",
                "Amplificadores valvulados ainda são utilizados em equipamentos de áudio."
            )
        )
    )
}