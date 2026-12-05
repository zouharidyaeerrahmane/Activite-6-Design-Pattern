# Comptes bancaires  Design Patterns

Application gère des comptes bancaires en mémoire et illustre **Builder, Singleton et Prototype**.

Les classes sont regroupées dans les packages `model`, `builder`, `repository` et `util`. Le repository utilise une `HashMap`, les recherches utilisent `Optional` et `Predicate`, et Jackson affiche les objets en JSON.


## 1. Builder

`BankAccount.AccountBuilder` construit un compte étape par étape. Chaque méthode retourne le même Builder, puis `build()` retourne le compte. `BankDirector.accountBuilder()` fournit ce Builder.

La démonstration compare le constructeur, les setters et le Builder : les trois comptes possèdent les mêmes valeurs, dont un solde de **25 000 MAD**.

![Builder dans le terminal intégré d’IntelliJ IDEA](screenshots/builder-intellij.png)

## 2. Singleton et accès concurrents

`AccountRepositoryImpl` possède un constructeur privé et une instance `static final`, initialisée dans un bloc statique. Les appels à `getInstance()` retournent cette même instance.

La démonstration crée un compte, modifie son solde à **35 000**, puis le supprime. La recherche retourne alors `Optional.empty`.

Une autre démonstration lance **10 threads**, chacun ajoutant 10 comptes. `synchronized` protège le compteur et la collection ; `join()` attend la fin des threads. On obtient **100 comptes**, avec un dernier identifiant égal à **100**.

![Singleton et threads dans le terminal intégré d’IntelliJ IDEA](screenshots/singleton-intellij.png)

## 3. Prototype

`BankAccount` et `Customer` implémentent `Cloneable`. Leur méthode `clone()` utilise `super.clone()`. Le compte clone aussi son client pour éviter de partager cet objet mutable.

Après modification de l’original, le clone conserve son solde de **6 000 MAD** et son client **Hassan**. Une simple affectation, au contraire, reste un alias du même objet.

![Prototype dans le terminal intégré d’IntelliJ IDEA](screenshots/prototype-intellij.png)
