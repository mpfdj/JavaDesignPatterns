Het **Factory Method** design pattern wordt gebruikt om **objectcreatie te encapsuleren** zodat *subklassen bepalen welk concreet object wordt aangemaakt*, in plaats van dat de basisklasse dit hardcoded doet.

## 🎯 Het probleem dat Factory Method oplost

### **Probleem**

Je hebt een klasse die een object moet aanmaken, maar:

*   je wilt **niet** dat de basisklasse weet welke concrete implementatie gemaakt moet worden;
*   of de “welke-implementatie”-keuze moet **uitbreidbaar** zijn;
*   of je wilt runtime keuzes kunnen maken zonder `if-else` of `switch` door de code heen.

### **Kort:**

➡️ *Hoe maak ik een object, zonder in de klasse te moeten vastleggen welke concrete klasse het is?*

## 💡 De oplossing: Factory Method

De basisklasse declareert een **factory method**, maar implementeert die niet.  
Subklassen **override** deze method om zelf te bepalen welk concreet object wordt gemaakt.

***

## 📌 Wanneer gebruik je Factory Method?

Gebruik het wanneer:

### ✓ 1. Een klasse niet moet weten welke concrete subclass instanties worden gebruikt

Bijvoorbeeld in een framework of library.

### ✓ 2. De keuze welk object wordt gemaakt moet **overdraagbaar** zijn aan subklassen

Dus instelbaar gedrag door overerving.

### ✓ 3. Je `new`-statements wilt vermijden in de hoofdlogica

Dit maakt de code:

*   flexibeler
*   beter testbaar
*   makkelijker uitbreidbaar

### ✓ 4. Je *één* product maakt (i.t.t. Abstract Factory → meerdere producten)

***

## 🧩 Eenvoudig Java-voorbeeld

### Zonder Factory Method (slechte extensie)

```java
class Logger {
    void log(String msg) {
        FileWriter writer = new FileWriter("app.log"); // hardcoded
        writer.write(msg);
    }
}
```

### Met Factory Method

```java
abstract class Logger {
    // Factory Method
    protected abstract Writer createWriter();

    public void log(String msg) throws Exception {
        Writer writer = createWriter();
        writer.write(msg);
    }
}

class FileLogger extends Logger {
    @Override
    protected Writer createWriter() {
        return new FileWriter("app.log");
    }
}

class ConsoleLogger extends Logger {
    @Override
    protected Writer createWriter() {
        return new OutputStreamWriter(System.out);
    }
}
```

Clientcode:

```java
Logger logger = new FileLogger();
logger.log("Hello!");
```

➡️ De basisklasse **Logger** weet niets van FileWriter of OutputStreamWriter.  
➡️ Subklassen kiezen zelf het concrete type.

***

## 🆚 Verschil met Abstract Factory?

| Pattern              | Probleem dat het oplost                              | Aantal producten   |
| -------------------- | ---------------------------------------------------- | ------------------ |
| **Factory Method**   | Laat *subklassen* bepalen welk product wordt gemaakt | 1 producttype      |
| **Abstract Factory** | Maakt *families* van gerelateerde producten          | Meerdere producten |

***

## 🪶 Samenvatting in één zin

**Factory Method wordt gebruikt wanneer je de creatielogica wilt verplaatsen naar subklassen zodat de basisklasse niet afhankelijk is van concrete implementaties.**

***

Wil je er ook een voorbeeld bij uit **Spring Boot**, **TIBCO**, of **Java microservices**?
