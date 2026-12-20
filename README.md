# calculatrice-ci

Projet Maven utilise pour l'activite n°2 du cours DevOps : mise en place d'un pipeline
d'integration continue avec Jenkins.

## Construire en local

```
mvn clean package
```

Les tests JUnit 5 sont lances pendant la phase `test`, le jar est produit dans `target/`.

## Integration continue

Ce depot est construit automatiquement par Jenkins (Poll SCM) a chaque nouveau commit sur la branche main.

