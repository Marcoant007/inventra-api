# Glossário de domínio

## Organization

Tenant proprietário dos dados. Patrimônios, usuários, locais e movimentações são isolados por organização.

## Asset

Bem individual rastreável. Pode possuir patrimônio, serial, categoria, marca, modelo, datas, documentos, condição, status, localização e custódia.

## AssetTag / PatrimonyNumber

Identificador patrimonial único dentro da organização. Deve ser modelado como value object quando fizer sentido.

## Location

Local físico hierárquico. Exemplos: unidade, prédio, andar, sala, almoxarifado, obra ou veículo.

## Custodian

Pessoa ou setor responsável pela custódia do ativo. Custódia não é a mesma coisa que localização.

## AssetMovement

Fato histórico de negócio. Exemplos:

- REGISTERED
- CHECKED_OUT
- RETURNED
- TRANSFERRED
- SENT_TO_MAINTENANCE
- RETURNED_FROM_MAINTENANCE
- CONDITION_CHANGED
- MARKED_NOT_FOUND
- DEACTIVATED
- DISPOSED

Deve registrar, conforme o evento:

- ativo e organização;
- tipo;
- origem e destino;
- custodiante anterior e novo;
- condição anterior e nova;
- responsável pela operação;
- motivo;
- data e hora;
- observações e evidências.

## InventoryCampaign

Campanha periódica de conferência física. Contém escopo, locais esperados, progresso e divergências.

## InventoryCheck

Resultado da conferência de um ativo em uma campanha: encontrado, local divergente, condição divergente, não encontrado ou não cadastrado.

## MaintenanceOrder

Registro operacional de avaria ou manutenção, com problema, prioridade, fornecedor, custos, prazos e status.

## Linguagem

Prefira termos de domínio específicos. Evite nomes genéricos como `Item`, `Data`, `Manager`, `Utils`, `Processor` e `Handler` quando houver um termo de negócio melhor.
