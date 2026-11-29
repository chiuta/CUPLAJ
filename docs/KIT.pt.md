# CUPLAJ — Kit de teatro: lista de verificação de Wi‑Fi e bateria

[English](KIT.md) · [Română](KIT.ro.md) · [Français](KIT.fr.md) · [Italiano](KIT.it.md) · [Español](KIT.es.md) · [Português](KIT.pt.md) · [Deutsch](KIT.de.md) · [Magyar](KIT.hu.md)

_Version: 1.10.0 · 2026-11-29_

Uma lista de verificação imprimível para usar o CUPLAJ num espetáculo. Só repete o que a app e o seu guia documentam. O CUPLAJ **ainda não foi testado em dispositivos físicos** (veja o README): ensaie com os seus próprios telefones antes do público.

## Semanas antes

- [ ] Ensaie com telefones reais. A revisão recomenda um primeiro teste com 10–20 telefones num ponto de acesso, depois num router, anotando latência, chamadas perdidas e bateria (`docs/REVIEW.md`).
- [ ] Defina os papéis: um telefone **Controlo** (número 100), **atores** (201 em diante, precisam do PIN) e **espectadores** (números de seis dígitos).
- [ ] Construa o guião (lista de cues) e exporte-o como JSON como cópia de segurança.
- [ ] Escolha o pequeno conjunto de cues que vai mesmo usar.

## Wi‑Fi e ligações

- [ ] Use uma só rede Wi‑Fi para todos os telefones, ou o ponto de acesso do telefone de controlo.
- [ ] Num router, desative o *isolamento de clientes*, senão os telefones não se veem.
- [ ] Ligação Bluetooth: curto alcance e cerca de 7 telefones por hub. Para mais, use Wi‑Fi ou ponto de acesso.
- [ ] Defina um PIN (e, se quiser, um código de sala) no hub. Afastam estranhos honestos; não são criptografia.
- [ ] iPhone como controlo: ative *Ponto de acesso pessoal*; Bluetooth, Wi‑Fi Direct e a porta silenciosa de SMS/chamadas não existem no iOS.

## Telefones e bateria

- [ ] Carregue todos os telefones. O controlo mostra os níveis de bateria e avisa abaixo de 20 %; mantenha o telefone de controlo ligado à corrente.
- [ ] Android: instale o APK, conceda as permissões de microfone e notificações e, no menu **Aa**, escolha *Manter a app ativa* (otimização da bateria).
- [ ] O Android pode avisar sobre apps instaladas fora do Google Play (Play Protect): *Mais detalhes* e depois *Instalar mesmo assim*.
- [ ] iPhone/iPad: permita Rede local, Microfone e Notificações; mantenha a app aberta com o ecrã ligado (*Bloqueio automático: Nunca*); no iOS 16+ ative o Modo de programador.

## Antes de abrir as portas

- [ ] No telefone de controlo escolha **Controlo** e depois *Iniciar o hub*; anote o PIN.
- [ ] Ligue cada telefone (*Encontrar e juntar automaticamente* ou uma ligação de convite) e verifique que aparece no controlo com número e nível de bateria.
- [ ] Envie uma chamada de teste e um cue de teste a cada grupo (por exemplo *balcão*, *cave*).
- [ ] Experimente uma vez o cue PANIC e o cue de segurança das luzes de sala, para a equipa saber o que fazem.

## Depois do espetáculo

- [ ] *Ferramentas do espetáculo → Relatório* guarda um ficheiro Markdown com totais, chamadas, mensagens, entradas em zonas e bateria por telefone, mais a cronologia.
- [ ] Para o espetáculo seguinte, use *Repor a memória do hub* no menu **Aa** se números e acoplamentos devem começar do zero.

Documentado no [guia de utilização](GUIDE.pt.md); os limites das provas estão indicados no README.
