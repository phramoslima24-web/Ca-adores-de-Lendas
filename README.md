# Caçadores de Lendas

Mod de exploração e investigação paranormal para **Minecraft 1.20.1**, **Forge 47.2.x** e **Java 17**.

## Conteúdo implementado
- Câmera de investigação: pode registrar aparições fictícias e adicionar evidências.
- Gravador de áudio: pode captar vozes anômalas fictícias e adicionar evidências.
- Detector EMF: apresenta leituras de atividade paranormal; leituras altas contam como evidência.
- Diário de campo: consulta o total de evidências da investigação.
- Lanterna: equipamento de exploração.
- Os equipamentos têm intervalo curto entre usos para evitar spam.

## Dependências e arquivos enviados
- Immersive Vehicles (mod ID `mts`) 25.0.0.
- MTS Official Pack (mod ID `mtsofficialpack`) 30.
- Official Automobile Pack (mod ID `oamp`) 4.
- Os dois packs de veículos exigem Immersive Vehicles e devem ser instalados junto dele na pasta `mods`.

O TaCZ foi identificado entre os arquivos recebidos, mas não é integrado pelo Caçadores de Lendas.

## Compilar
1. Instale Java 17.
2. Execute `gradle build` na raiz do projeto.
3. O JAR será gerado em `build/libs/`.

## Estado do projeto
Esta é uma primeira versão jogável dos equipamentos e do contador de evidências. A cidade/mundo personalizado, estruturas, aparições visuais, sistema completo de missões e eventos ambientais ainda precisam ser implementados e testados. Não é correto chamar esta versão de mod completo ainda.
