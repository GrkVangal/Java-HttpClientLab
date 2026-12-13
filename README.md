# Java HTTP Client Lab

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk" alt="Java 21">
  <img src="https://img.shields.io/badge/HTTP-Client-blue" alt="HTTP Client">
  <img src="https://img.shields.io/badge/Level-Beginner-green" alt="Beginner">
  <img src="https://img.shields.io/badge/Project-Educational-purple" alt="Educational">
</p>

## Επικοινωνία με ιστοσελίδες και διακομιστές μέσω HttpClient

Ένα εκπαιδευτικό εργαστήριο Java που παρουσιάζει τον τρόπο επικοινωνίας μιας εφαρμογής με ιστοσελίδες, HTTP servers και Web APIs χρησιμοποιώντας την ενσωματωμένη κλάση `HttpClient`.

Μέσα από θεωρία, παραδείγματα κώδικα και πρακτικές ασκήσεις, εξοικειωνόμαστε με τις βασικές λειτουργίες του HTTP και τη διαχείριση αιτημάτων και αποκρίσεων.

---

## Περιεχόμενα

1. [Εισαγωγή στην επικοινωνία μέσω δικτύου](#1-εισαγωγή-στην-επικοινωνία-μέσω-δικτύου)
2. [Client και Server](#2-client-and-server)
3. [Η διεύθυνση URL](#3-η-διεύθυνση-url)
4. [Εισαγωγή στο HttpClient](#4-εισαγωγή-στο-httpclient)
5. [Το πρώτο πρόγραμμα HttpClient](#5-το-πρώτο-μας-πρόγραμμα-httpclient)
6. [Αναλυτική εξήγηση του προγράμματος](#6-αναλυτική-εξήγηση-του-προγράμματος)
7. [HTTP GET](#7-τι-είναι-το-http-get)
8. [HTTP Response](#8-το-http-response)
9. [HTTP Status Codes](#9-οι-κωδικοί-κατάστασης-http)
10. [HTTP Headers](#10-τι-είναι-τα-http-headers)
11. [Διαχείριση σφαλμάτων](#11-διαχείριση-σφαλμάτων-στον-httpclient)
12. [Εισαγωγή URL από το πληκτρολόγιο](#12-ανάγνωση-διεύθυνσης-από-το-πληκτρολόγιο)
13. [Web APIs](#13-από-τον-httpclient-στα-web-apis)
14. [JSON](#14-τι-είναι-το-json)
15. [Τοπικό API και HttpClient](#15-τοπικό-api-και-httpclient)
16. [HTTP Methods](#16-εισαγωγή-στις-μεθόδους-των-web-apis)
17. [Αποστολή δεδομένων με POST](#17-αποστολή-δεδομένων-με-post)
18. [Τελικές ασκήσεις εργαστηρίου](#18-τελικές-ασκήσεις-εργαστηρίου)
19. [Mini HTTP Explorer](#εργασία-αξιολόγησης--mini-http-explorer)
20. [Ερωτήσεις κατανόησης](#ερωτήσεις-κατανόησης)

---

## Πληροφορίες εργαστηρίου

| Χαρακτηριστικό | Περιγραφή |
|---|---|
| Διάρκεια | 3 ώρες |
| Γλώσσα προγραμματισμού | Java |
| Περιβάλλον | JDK 21, Apache NetBeans |
| Επίπεδο | Αρχάριοι |
| Βιβλιοθήκες | Java Standard Library |
| Βασικό πακέτο | `java.net.http` |

### Προαπαιτούμενα

- Μεταβλητές και τύποι δεδομένων.
- Strings (`String`).
- Κλάσεις και αντικείμενα.
- Μέθοδοι και `main()`.
- Βασική χρήση του περιβάλλοντος ανάπτυξης Java.

---

# 1. Εισαγωγή στην επικοινωνία μέσω δικτύου

Μέχρι σήμερα έχουμε γράψει προγράμματα Java που εκτελούνται στον υπολογιστή μας. Διαβάζουν δεδομένα από το πληκτρολόγιο, κάνουν υπολογισμούς και εμφανίζουν αποτελέσματα στην οθόνη.

Στην πράξη, όμως, οι περισσότερες σύγχρονες εφαρμογές χρειάζεται να επικοινωνούν με άλλους υπολογιστές.

Παραδείγματα:

- Μια εφαρμογή πρόγνωσης καιρού επικοινωνεί με έναν διακομιστή που διαθέτει μετεωρολογικές πληροφορίες.
- Μια εφαρμογή κρατήσεων ελέγχει τη διαθεσιμότητα δωματίων.
- Ένα ηλεκτρονικό κατάστημα ενημερώνει το απόθεμα των προϊόντων του.
- Μια εφαρμογή τραπεζικών συναλλαγών στέλνει αιτήματα σε προστατευμένα συστήματα.

Για να επικοινωνήσουν δύο υπολογιστές, χρειάζεται να συμφωνούν σε ορισμένους κανόνες. Οι κανόνες αυτοί ονομάζονται πρωτόκολλα επικοινωνίας.

Ένα από τα σημαντικότερα πρωτόκολλα είναι το **HTTP (Hypertext Transfer Protocol)**.

Το HTTP χρησιμοποιείται για την ανταλλαγή αιτημάτων και αποκρίσεων μεταξύ εφαρμογών. Ο browser χρησιμοποιεί HTTP ή HTTPS όταν επισκεπτόμαστε μια ιστοσελίδα, αλλά το ίδιο μπορούν να κάνουν προγράμματα γραμμένα σε Java, Python, C# και άλλες γλώσσες.

# 2. Client and Server

Στην επικοινωνία HTTP διακρίνουμε δύο βασικούς ρόλους.

- **Client:** Το πρόγραμμα που ξεκινά την επικοινωνία στέλνοντας ένα αίτημα.
- **Server:** Το πρόγραμμα που δέχεται το αίτημα, το επεξεργάζεται και επιστρέφει μια απάντηση.

Όταν πληκτρολογούμε μια διεύθυνση στον browser, ο browser ενεργεί ως client. Στέλνει αίτημα στον server που φιλοξενεί την ιστοσελίδα και λαμβάνει την απάντηση.

Στο εργαστήριο θα δημιουργήσουμε τον δικό μας HTTP client χρησιμοποιώντας Java.

# 3. Η διεύθυνση URL

Κάθε αίτημα HTTP χρειάζεται να κατευθυνθεί σε κάποια διεύθυνση.

Παράδειγμα:

```text
https://example.com/products?id=5
```

Τα βασικά τμήματα είναι:

| Τμήμα | Σημασία |
|---|---|
| `https` | Το πρωτόκολλο επικοινωνίας |
| `example.com` | Το όνομα του διακομιστή |
| `/products` | Η διαδρομή του ζητούμενου πόρου |
| `?id=5` | Μια παράμετρος που μεταφέρεται στη διεύθυνση |

Το HTTPS είναι το HTTP με προστασία της επικοινωνίας μέσω TLS. Τα δεδομένα που ανταλλάσσονται προστατεύονται από υποκλοπή και αλλοίωση κατά τη μεταφορά, εφόσον η σύνδεση και η επαλήθευση του διακομιστή πραγματοποιούνται σωστά.

Στην Java χρησιμοποιούμε την κλάση `URI` για να αναπαριστούμε τέτοιες διευθύνσεις.

```java
URI address = URI.create("https://example.com/");
```

# 4. Εισαγωγή στο HttpClient

Το `HttpClient` είναι μια κλάση της Java που μας επιτρέπει να στέλνουμε αιτήματα HTTP και να λαμβάνουμε τις αντίστοιχες απαντήσεις.

Ανήκει στο πακέτο:

```java
java.net.http
```

Οι τρεις βασικές κλάσεις που θα χρησιμοποιήσουμε είναι:

| Κλάση | Ρόλος |
|---|---|
| `HttpClient` | Διαχειρίζεται την επικοινωνία HTTP |
| `HttpRequest` | Περιγράφει το αίτημα που θα σταλεί |
| `HttpResponse` | Περιέχει την απάντηση του server |

Το `HttpClient` περιλαμβάνεται στο JDK 21. Δεν απαιτείται εγκατάσταση εξωτερικής βιβλιοθήκης.

# 5. Το πρώτο μας πρόγραμμα HttpClient

Δημιουργήστε στο NetBeans ένα Java Application με όνομα `HttpClientLab`.

Προσθέστε μια κλάση `FirstHttpClient` με μέθοδο `main()`.

Εάν το NetBeans έχει δημιουργήσει γραμμή `package`, διατηρήστε τη στην αρχή του αρχείου και τοποθετήστε τις εντολές `import` αμέσως μετά.

```java
package com.mycompany.firsthttpclient;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class FirstHttpClient {

    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.youtube.com/"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println(response.body());
    }
}
```

Το πρόγραμμα επισκέπτεται τη διεύθυνση `https://www.youtube.com/`, λαμβάνει την απάντηση και εμφανίζει το περιεχόμενό της στην κονσόλα.

Η απάντηση είναι κώδικας HTML. Επειδή το πρόγραμμα Java δεν είναι browser, δεν εμφανίζει μια μορφοποιημένη ιστοσελίδα. Εμφανίζει το κείμενο HTML που παρέλαβε.

## Άσκηση 1

Αλλάξτε τη διεύθυνση του προγράμματος ώστε να επισκέπτεται μια άλλη δημόσια ιστοσελίδα.

Παρατηρήστε το περιεχόμενο που επιστρέφεται.

Απαντήστε:

1. Εμφανίζεται η ιστοσελίδα όπως στον browser;
2. Γιατί βλέπουμε κώδικα HTML;
3. Ποιο πρόγραμμα είναι ο client;
4. Ποιος είναι ο ρόλος του server;

# 6. Αναλυτική εξήγηση του προγράμματος

### Δημιουργία HttpClient

```java
HttpClient client = HttpClient.newHttpClient();
```

Δημιουργούμε ένα αντικείμενο `HttpClient` που θα αναλάβει την επικοινωνία με τον server.

Το αντικείμενο αυτό μπορεί να χρησιμοποιηθεί για περισσότερα από ένα αιτήματα. Δεν χρειάζεται να δημιουργούμε καινούργιο `HttpClient` κάθε φορά που ζητάμε πληροφορίες.

### Δημιουργία HttpRequest

```java
HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create("https://example.com/"))
        .GET()
        .build();
```

Δημιουργούμε ένα αίτημα HTTP.

- `newBuilder()`: Ξεκινά την κατασκευή του αιτήματος.
- `uri()`: Ορίζει τη διεύθυνση στην οποία θα σταλεί.
- `GET()`: Δηλώνει ότι θέλουμε να ζητήσουμε την αναπαράσταση ενός πόρου.
- `build()`: Ολοκληρώνει τη δημιουργία του αντικειμένου `HttpRequest`.

### Αποστολή του αιτήματος

```java
HttpResponse<String> response = client.send(
        request,
        HttpResponse.BodyHandlers.ofString());
```

Η μέθοδος `send()` στέλνει το αίτημα και περιμένει να παραληφθεί η απάντηση.

Το `BodyHandlers.ofString()` δηλώνει ότι θέλουμε το σώμα της απάντησης να μετατραπεί σε `String`.

Η μεταβλητή `response` περιέχει την απάντηση που λάβαμε.

### Εμφάνιση της απάντησης

```java
System.out.println(response.body());
```

Η `body()` επιστρέφει το περιεχόμενο της απάντησης.

## Άσκηση 2

Στο προηγούμενο πρόγραμμα εντοπίστε:

- Την εντολή που καθορίζει τη διεύθυνση.
- Την εντολή που επιλέγει τη μέθοδο GET.
- Την εντολή που στέλνει το αίτημα.
- Την εντολή που εμφανίζει την απάντηση.

Αλλάξτε το όνομα της μεταβλητής `request` σε `myRequest`, κάνοντας όλες τις απαραίτητες αλλαγές.

# 7. Τι είναι το HTTP GET;

Το GET είναι μία από τις μεθόδους του HTTP.

Με ένα αίτημα GET ζητάμε από τον server να μας επιστρέψει την αναπαράσταση ενός συγκεκριμένου πόρου.

Παραδείγματα:

```http
GET / HTTP/1.1
Host: example.com
```

```http
GET /products HTTP/1.1
Host: example.com
```

Ο server εξετάζει τη διεύθυνση και αποφασίζει ποια απάντηση θα επιστρέψει.

Η μέθοδος GET χρησιμοποιείται για ανάκτηση πληροφοριών. Σύμφωνα με τους κανόνες του HTTP, θεωρείται *safe method*, δηλαδή ο client δεν ζητά να μεταβληθεί η κατάσταση του συστήματος.

## Άσκηση 2 – Επανάληψη

Εντοπίστε στο πρώτο πρόγραμμα τις εντολές που χρησιμοποιούνται για τη δημιουργία και αποστολή ενός GET request.

# 8. Το HTTP Response

Η απάντηση ενός server δεν περιέχει μόνο το κείμενο μιας ιστοσελίδας. Περιλαμβάνει επίσης πληροφορίες για την κατάσταση του αιτήματος και για το περιεχόμενο που επιστρέφεται.

Στην Java μπορούμε να διαβάσουμε:

| Μέθοδος | Περιγραφή |
|---|---|
| `response.statusCode()` | Τον κωδικό κατάστασης |
| `response.headers()` | Τα headers της απάντησης |
| `response.body()` | Το περιεχόμενο της απάντησης |

Ας τροποποιήσουμε το πρόγραμμά μας:

```java
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpResponseExample {

    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://example.com/"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println("HTTP Status:");
        System.out.println(response.statusCode());

        System.out.println("HTTP Headers:");
        System.out.println(response.headers().map());

        System.out.println("Response Body:");
        System.out.println(response.body());
    }
}
```

# 9. Οι κωδικοί κατάστασης HTTP

Οι κωδικοί κατάστασης ενημερώνουν τον client για το αποτέλεσμα της αίτησης.

| Κωδικός | Περιγραφή |
|---|---|
| `200` | Το αίτημα ολοκληρώθηκε επιτυχώς |
| `201` | Δημιουργήθηκε ένας νέος πόρος |
| `204` | Το αίτημα ολοκληρώθηκε χωρίς σώμα απάντησης |
| `301` | Μόνιμη ανακατεύθυνση |
| `302` | Προσωρινή ανακατεύθυνση |
| `400` | Το αίτημα έχει κάποιο πρόβλημα |
| `401` | Απαιτούνται έγκυρα διαπιστευτήρια |
| `403` | Ο server αρνείται την πρόσβαση |
| `404` | Ο ζητούμενος πόρος δεν βρέθηκε |
| `405` | Η μέθοδος HTTP δεν επιτρέπεται για τον πόρο |
| `429` | Έχουν σταλεί υπερβολικά πολλά αιτήματα |
| `500` | Εσωτερικό σφάλμα του server |
| `503` | Η υπηρεσία δεν είναι προσωρινά διαθέσιμη |

Οι κωδικοί χωρίζονται σε πέντε βασικές κατηγορίες:

- `1xx`: Πληροφοριακές απαντήσεις.
- `2xx`: Επιτυχής επεξεργασία.
- `3xx`: Ανακατευθύνσεις.
- `4xx`: Προβλήματα που σχετίζονται με το αίτημα του client.
- `5xx`: Προβλήματα κατά την εξυπηρέτηση από τον server.

**Σημαντικό:** Η HTTP απάντηση `404` δεν σημαίνει ότι απέτυχε η σύνδεση με τον server. Η σύνδεση πραγματοποιήθηκε και ο server απάντησε ότι δεν βρήκε τον ζητούμενο πόρο.

## Άσκηση 3

Τροποποιήστε το πρόγραμμα ώστε να εμφανίζει:

```text
Connecting to server...

HTTP Status: ...
```

Στη συνέχεια προσθέστε:

```java
if (response.statusCode() == 200) {
    System.out.println("Success!");
} else {
    System.out.println("Request was not successful.");
}
```

Εξηγήστε γιατί αυτή η συνθήκη δεν θεωρεί επιτυχείς άλλους κωδικούς της κατηγορίας `2xx`.

# 10. Τι είναι τα HTTP Headers;

Τα headers μεταφέρουν πληροφορίες για το αίτημα ή την απάντηση.

Για παράδειγμα, ένας client μπορεί να δηλώνει ποια μορφή δεδομένων προτιμά να λάβει. Ο server μπορεί να ενημερώνει τον client για τον τύπο των δεδομένων που επέστρεψε.

Συνηθισμένα headers:

| Header | Χρήση |
|---|---|
| `Content-Type` | Τύπος περιεχομένου |
| `Accept` | Τύποι περιεχομένου που δέχεται ο client |
| `User-Agent` | Πληροφορίες για το πρόγραμμα που στέλνει το αίτημα |
| `Authorization` | Διαπιστευτήρια πρόσβασης |
| `Content-Length` | Μέγεθος του περιεχομένου σε bytes |
| `Cache-Control` | Οδηγίες προσωρινής αποθήκευσης |

Στη Java μπορούμε να προσθέσουμε ένα header κατά τη δημιουργία του αιτήματος:

```java
HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create("https://example.com/"))
        .header("Accept", "text/html")
        .GET()
        .build();
```

Το header `Accept: text/html` δηλώνει ότι ο client προτιμά να λάβει περιεχόμενο HTML. Ο server μπορεί να χρησιμοποιήσει αυτή την πληροφορία για να επιλέξει τη μορφή της απάντησής του.

Μπορούμε επίσης να διαβάσουμε συγκεκριμένο header:

```java
String contentType = response.headers()
        .firstValue("Content-Type")
        .orElse("Unknown");

System.out.println(contentType);
```

- Η `firstValue()` αναζητά την πρώτη τιμή του συγκεκριμένου header.
- Η `orElse("Unknown")` ορίζει τι θα χρησιμοποιηθεί αν ο server δεν έχει στείλει αυτό το header.

## Άσκηση 4

Τροποποιήστε τον κώδικα ώστε να εμφανίζει:

```text
Status: ...
Content Type: ...
```

Προσθέστε επίσης στο αίτημα:

```java
.header("User-Agent", "JavaStudentClient/1.0")
```

Ποιος είναι ο σκοπός αυτού του header;

# 11. Διαχείριση σφαλμάτων στον HttpClient

Μέχρι τώρα τα προγράμματά μας υποθέτουν ότι η επικοινωνία θα πραγματοποιηθεί κανονικά.

Στην πραγματικότητα μπορεί:

- Να μην υπάρχει σύνδεση στο δίκτυο.
- Να είναι απενεργοποιημένος ο server.
- Να μην μπορεί να βρεθεί η διεύθυνση του server.
- Να καθυστερήσει υπερβολικά η απάντηση.
- Να αποτύχει η ασφαλής σύνδεση HTTPS.

Το πρόγραμμα πρέπει να μπορεί να διαχειρίζεται τέτοια προβλήματα.

Η Java χρησιμοποιεί εξαιρέσεις (*exceptions*) για να μας ενημερώσει ότι μια λειτουργία απέτυχε.

```java
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.io.IOException;
import java.time.Duration;

public class SafeHttpClient {

    public static void main(String[] args) {

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://example.com/"))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        try {

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            System.out.println("Status: " + response.statusCode());
            System.out.println(response.body());

        } catch (HttpTimeoutException e) {

            System.out.println("The request timed out.");

        } catch (IOException e) {

            System.out.println("Communication error: "
                    + e.getMessage());

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("The request was interrupted.");
        }
    }
}
```

### Επεξήγηση

- `connectTimeout(Duration.ofSeconds(5))`: Ορίζει μέγιστο χρόνο αναμονής πέντε δευτερολέπτων για τη δημιουργία της σύνδεσης.
- `.timeout(Duration.ofSeconds(10))`: Ορίζει χρονικό όριο για το συγκεκριμένο αίτημα.
- `try`: Περιέχει τον κώδικα που επιχειρούμε να εκτελέσουμε.
- `catch`: Καθορίζει τι θα γίνει εάν προκύψει κάποια εξαίρεση.
- `IOException`: Καλύπτει προβλήματα εισόδου και εξόδου, όπως αποτυχίες επικοινωνίας μέσω δικτύου.
- `InterruptedException`: Μπορεί να εμφανιστεί εάν διακοπεί το νήμα που περιμένει την απάντηση.

## Άσκηση 5

Αλλάξτε τον χρόνο αναμονής σύνδεσης σε τρία δευτερόλεπτα.

Στη συνέχεια αλλάξτε τη διεύθυνση ώστε να χρησιμοποιεί έναν τοπικό server που δεν λειτουργεί:

```java
.uri(URI.create("http://127.0.0.1:8099/"))
```

Εκτελέστε το πρόγραμμα.

1. Ποια εξαίρεση εμφανίζεται;
2. Εξηγήστε γιατί δεν λαμβάνουμε HTTP status `404`.

# 12. Ανάγνωση διεύθυνσης από το πληκτρολόγιο

Μέχρι τώρα η διεύθυνση της ιστοσελίδας ήταν γραμμένη μέσα στον κώδικά μας.

Θα τροποποιήσουμε το πρόγραμμα ώστε ο χρήστης να μπορεί να πληκτρολογεί τη διεύθυνση.

```java
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class UserHttpClient {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter website URL: ");
        String url = scanner.nextLine();

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println("Status: " + response.statusCode());
        System.out.println(response.body());

        scanner.close();
    }
}
```

Εκτελέστε το πρόγραμμα πληκτρολογώντας:

```text
https://example.com/
```

**Προσοχή:** Πρέπει να συμπληρώνετε ολόκληρη τη διεύθυνση, μαζί με το `https://`.

Το πρόγραμμα αυτό είναι απλοποιημένο για εκπαιδευτικούς σκοπούς. Δεν ελέγχει αν η διεύθυνση που πληκτρολογεί ο χρήστης είναι σωστή και δεν διαχειρίζεται εξαιρέσεις. Θα προσθέσουμε αυτούς τους ελέγχους στις ασκήσεις.

## Άσκηση 6

Τροποποιήστε το πρόγραμμα ώστε να εμφανίζει πρώτα:

```text
Java HTTP Client
----------------
Enter website URL:
```

Μετά την επικοινωνία να εμφανίζει:

```text
Request completed.
HTTP status: ...
```

Προσθέστε μια συνθήκη `if` ώστε το πρόγραμμα να εμφανίζει μήνυμα επιτυχίας για τους κωδικούς από 200 έως 299.

## Άσκηση 7

Προσθέστε στο πρόγραμμα μια επαναληπτική δομή `while`, ώστε να επιτρέπει στον χρήστη να επισκέπτεται περισσότερες από μία διευθύνσεις.

Το πρόγραμμα πρέπει να τερματίζεται όταν ο χρήστης πληκτρολογεί:

```text
exit
```

**Βοήθεια:** Χρησιμοποιήστε τη μέθοδο `equalsIgnoreCase()` για να ελέγξετε αν ο χρήστης πληκτρολόγησε τη λέξη `exit`.

# 13. Από τον HttpClient στα Web APIs

Μέχρι τώρα ο `HttpClient` ζητούσε κυρίως περιεχόμενο ιστοσελίδων.

Ας υποθέσουμε ότι κατασκευάζουμε μια εφαρμογή για μια σχολή. Η εφαρμογή πρέπει να εμφανίζει τα ονόματα και τους βαθμούς των φοιτητών.

Δεν θέλουμε να κατεβάσουμε μια ολόκληρη ιστοσελίδα και να αναζητήσουμε μέσα στον HTML κώδικα τα δεδομένα που χρειαζόμαστε. Θα ήταν προτιμότερο να ζητήσουμε κατευθείαν τα δεδομένα σε μια οργανωμένη μορφή.

Αυτό είναι ένα από τα συνηθέστερα προβλήματα που λύνουν τα Web APIs.

Ένα **API (Application Programming Interface)** είναι μια καθορισμένη διεπαφή που επιτρέπει σε ένα πρόγραμμα να χρησιμοποιεί λειτουργίες ή δεδομένα ενός άλλου συστήματος.

Ένα Web API διαθέτει τέτοιες λειτουργίες μέσω δικτύου. Συχνά χρησιμοποιεί HTTP.

Για παράδειγμα:

```http
GET http://127.0.0.1:8080/api/students
```

Ο server μπορεί να επιστρέφει:

```json
[
    {"id": 1, "name": "Maria", "grade": 18},
    {"id": 2, "name": "Nikos", "grade": 16},
    {"id": 3, "name": "Eleni", "grade": 20}
]
```

Η μορφή αυτή ονομάζεται JSON.

# 14. Τι είναι το JSON;

Το JSON (*JavaScript Object Notation*) είναι μια μορφή αναπαράστασης δεδομένων σε κείμενο.

Παρότι το όνομά του προέρχεται από τη JavaScript, χρησιμοποιείται από πολλές γλώσσες προγραμματισμού, συμπεριλαμβανομένης της Java.

Ένα αντικείμενο JSON περικλείεται σε άγκιστρα `{ }`:

```json
{
    "id": 1,
    "name": "Maria",
    "grade": 18
}
```

Ένας πίνακας JSON περικλείεται σε αγκύλες `[ ]`:

```json
[
    "Java",
    "Python",
    "C#"
]
```

Οι τιμές ενός αντικειμένου συνδέονται με ονόματα πεδίων.

Στο προηγούμενο παράδειγμα, το πεδίο `"name"` έχει τιμή `"Maria"`.

Οι τιμές μπορούν να είναι:

- Κείμενο, όπως `"Maria"`.
- Αριθμοί, όπως `18`.
- Λογικές τιμές, όπως `true` και `false`.
- Η τιμή `null`.
- Άλλα αντικείμενα JSON.
- Πίνακες JSON.

**Προσοχή:** Όταν η Java χρησιμοποιεί `BodyHandlers.ofString()`, το JSON λαμβάνεται ως απλό `String`. Δεν μετατρέπεται αυτομάτως σε αντικείμενα Java.

Η κανονική μετατροπή JSON σε αντικείμενα Java θα αποτελέσει αντικείμενο επόμενου μαθήματος.

# 15. Τοπικό API και HttpClient

Για την άσκηση αυτή χρησιμοποιούμε τον `ApiServer` που κατασκευάσαμε στο προηγούμενο παράδειγμα.

Ο server πρέπει να βρίσκεται σε λειτουργία στη διεύθυνση:

```text
http://127.0.0.1:8080
```

Η διεύθυνση `127.0.0.1` αναφέρεται στον ίδιο τον υπολογιστή στον οποίο εκτελείται το πρόγραμμα. Επομένως, ο server πρέπει να λειτουργεί στον υπολογιστή του κάθε φοιτητή ή να χρησιμοποιηθεί η πραγματική δικτυακή διεύθυνση ενός κοινόχρηστου εργαστηριακού server.

Δημιουργήστε την κλάση `StudentsClient`.

```java
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class StudentsClient {

    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        String url = "http://127.0.0.1:8080/api/students";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println("HTTP Status: "
                + response.statusCode());

        System.out.println("Students:");
        System.out.println(response.body());
    }
}
```

Η εφαρμογή επικοινωνεί με το API, λαμβάνει την απάντηση και εμφανίζει τον κατάλογο φοιτητών.

Παρατηρήστε ότι το μεγαλύτερο μέρος του κώδικα είναι ίδιο με το πρώτο παράδειγμα HttpClient. Η επικοινωνία εξακολουθεί να γίνεται μέσω HTTP. Εκείνο που άλλαξε είναι η λειτουργία του server και το είδος των δεδομένων που επιστρέφει.

## Άσκηση 8

Τροποποιήστε το πρόγραμμα ώστε να εμφανίζει τα δεδομένα μόνο εάν ο κωδικός κατάστασης είναι `200`.

Εάν ο server επιστρέψει διαφορετικό κωδικό, εμφανίστε:

```text
Unable to retrieve student data.
```

## Άσκηση 9

Διακόψτε τον `ApiServer` και εκτελέστε ξανά τον `StudentsClient`.

Παρατηρήστε το σφάλμα και εξηγήστε γιατί η Java δεν μπορεί να παραλάβει την απάντηση.

# 16. Εισαγωγή στις μεθόδους των Web APIs

Τα Web APIs μπορούν να χρησιμοποιούν διαφορετικές μεθόδους HTTP.

Οι κυριότερες είναι:

| Μέθοδος | Συνηθισμένη χρήση |
|---|---|
| GET | Ανάγνωση δεδομένων |
| POST | Υποβολή δεδομένων για επεξεργασία ή δημιουργία πόρου |
| PUT | Δημιουργία ή αντικατάσταση της κατάστασης ενός πόρου |
| PATCH | Μερική τροποποίηση πόρου |
| DELETE | Διαγραφή πόρου |

Σε ένα API διαχείρισης φοιτητών θα μπορούσαμε να έχουμε:

```http
GET /api/students
```

Για να ζητήσουμε όλους τους φοιτητές.

```http
GET /api/students/2
```

Για να ζητήσουμε τον φοιτητή με αναγνωριστικό 2.

```http
POST /api/students
```

Για να υποβάλουμε στοιχεία νέου φοιτητή.

```http
PUT /api/students/2
```

Για να αντικαταστήσουμε τα στοιχεία του.

```http
DELETE /api/students/2
```

Για να ζητήσουμε τη διαγραφή του.

Αυτά είναι παραδείγματα σχεδιασμού ενός API. Οι συγκεκριμένες διευθύνσεις πρέπει να έχουν υλοποιηθεί στον server για να λειτουργήσουν.

# 17. Αποστολή δεδομένων με POST

Το `HttpClient` δεν περιορίζεται στη μέθοδο GET.

Μπορούμε να στείλουμε δεδομένα χρησιμοποιώντας POST.

Για την επόμενη άσκηση θα χρησιμοποιήσουμε το endpoint `/api/echo` του τοπικού μας server. Το συγκεκριμένο endpoint δέχεται απλό κείμενο και επιστρέφει ένα μήνυμα που επιβεβαιώνει την παραλαβή του.

```java
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class PostExample {

    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        String url = "http://127.0.0.1:8080/api/echo";

        String message = "Hello from my Java application!";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "text/plain")
                .POST(HttpRequest.BodyPublishers.ofString(message))
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println("Status: " + response.statusCode());
        System.out.println(response.body());
    }
}
```

Η νέα εντολή είναι:

```java
.POST(HttpRequest.BodyPublishers.ofString(message))
```

Η `POST()` καθορίζει τη μέθοδο HTTP.

Η `BodyPublishers.ofString(message)` ορίζει ποια δεδομένα θα σταλούν μέσα στο σώμα του αιτήματος.

Το header:

```java
.header("Content-Type", "text/plain")
```

ενημερώνει τον server ότι το περιεχόμενο του αιτήματος είναι απλό κείμενο.

Η ίδια αρχή χρησιμοποιείται και όταν αποστέλλουμε JSON, αλλά τότε ο τύπος περιεχομένου είναι συνήθως `application/json` και το σώμα πρέπει να περιέχει έγκυρο JSON.

## Άσκηση 10

Τροποποιήστε το πρόγραμμα ώστε να στέλνει το ακόλουθο μήνυμα:

```text
My name is Nikos and I am learning Java HTTP.
```

Στη συνέχεια χρησιμοποιήστε `Scanner`, ώστε το μήνυμα να πληκτρολογείται από τον χρήστη.

## Άσκηση 11

Αλλάξτε τη μέθοδο POST σε GET:

```java
.GET()
```

Εκτελέστε το πρόγραμμα.

1. Ποια απάντηση επιστρέφει ο server;
2. Γιατί συμβαίνει αυτό;

# 18. Τελικές ασκήσεις εργαστηρίου

Οι παρακάτω ασκήσεις μπορούν να δοθούν ως ατομική εργασία. Δεν χρειάζονται καινούργιες βιβλιοθήκες ή εξωτερικές υπηρεσίες.

| Άσκηση | Περιγραφή | Δυσκολία |
|---|---|---|
| 12 | Δημιουργήστε πρόγραμμα που εμφανίζει μόνο το HTTP status μιας ιστοσελίδας. | Εύκολη |
| 13 | Εμφανίστε το `Content-Type` της απάντησης. | Εύκολη |
| 14 | Μετρήστε τους χαρακτήρες της απάντησης με `response.body().length()`. | Εύκολη |
| 15 | Εμφανίστε μόνο τους πρώτους 100 χαρακτήρες του σώματος, εφόσον υπάρχουν. | Μέτρια |
| 16 | Ζητήστε URL από το πληκτρολόγιο και πραγματοποιήστε GET. | Μέτρια |
| 17 | Προσθέστε χειρισμό `IOException` και `InterruptedException`. | Μέτρια |
| 18 | Προσθέστε χρονικό όριο 5 δευτερολέπτων στο request. | Μέτρια |
| 19 | Κάντε δύο διαδοχικά GET requests με το ίδιο αντικείμενο `HttpClient`. | Μέτρια |
| 20 | Κατασκευάστε πρόγραμμα που διαβάζει μήνυμα από το πληκτρολόγιο και το στέλνει με POST στο `/api/echo`. | Μέτρια |
| 21 | Δημιουργήστε μενού που επιτρέπει στον χρήστη να επιλέγει GET `/api/hello`, GET `/api/students` ή POST `/api/echo`. | Απαιτητική |

---

# Εργασία αξιολόγησης — Mini HTTP Explorer

Κατασκευάστε μια εφαρμογή Java με το ακόλουθο μενού:

```text
================================
       JAVA HTTP EXPLORER
================================

1. Visit a website
2. Display HTTP status
3. Display response headers
4. Get students from local API
5. Send message with POST
0. Exit

Choose an option:
```

### Απαιτήσεις εφαρμογής

Η εφαρμογή πρέπει να χρησιμοποιεί:

- `Scanner`
- `switch`
- `HttpClient`

Ο χρήστης θα μπορεί να επιλέγει μία λειτουργία, να βλέπει το αποτέλεσμα και να επιστρέφει στο αρχικό μενού.

Η επιλογή `0` θα τερματίζει το πρόγραμμα.

Όλες οι δικτυακές λειτουργίες πρέπει να περιλαμβάνουν κατάλληλο χειρισμό εξαιρέσεων, ώστε το πρόγραμμα να μην τερματίζεται απροσδόκητα όταν ένας server δεν απαντά.

### Περιγραφή επιλογών

| Επιλογή | Λειτουργία |
|---|---|
| 1 | Επίσκεψη σε ιστοσελίδα και εμφάνιση της απάντησης |
| 2 | Εμφάνιση HTTP status μιας ιστοσελίδας |
| 3 | Εμφάνιση response headers |
| 4 | Λήψη δεδομένων φοιτητών από το τοπικό API |
| 5 | Αποστολή μηνύματος μέσω POST |
| 0 | Τερματισμός εφαρμογής |

---

# Ερωτήσεις κατανόησης

1. Τι είναι το HTTP;
2. Ποια διαφορά υπάρχει ανάμεσα στον client και στον server;
3. Ποια είναι η χρησιμότητα της κλάσης `HttpClient`;
4. Τι αποθηκεύει ένα αντικείμενο `HttpRequest`;
5. Τι αποθηκεύει ένα αντικείμενο `HttpResponse`;
6. Τι κάνει η μέθοδος `GET()`;
7. Τι επιστρέφει η `response.statusCode()`;
8. Τι επιστρέφει η `response.body()`;
9. Τι σημαίνει ο κωδικός `404`;
10. Γιατί μια αποτυχημένη σύνδεση δεν ισοδυναμεί με HTTP status `404`;
11. Τι είναι ένα HTTP header;
12. Ποια διαφορά υπάρχει μεταξύ `Content-Type` και `Accept`;
13. Ποιος είναι ο σκοπός της `BodyHandlers.ofString()`;
14. Τι είναι το JSON;
15. Μπορεί ένας `HttpClient` να επικοινωνήσει με Web API που έχει γραφτεί σε Python ή C#;
16. Ποια διαφορά υπάρχει ανάμεσα στη λήψη HTML και στη λήψη JSON;
17. Γιατί χρησιμοποιούμε HTTPS όταν ανταλλάσσουμε ευαίσθητα δεδομένα;
18. Τι θα συμβεί αν ο server διακοπεί πριν ολοκληρωθεί το αίτημα;

---


## Τεχνολογίες

- Java 21
- JDK
- Apache NetBeans
- HTTP / HTTPS
- Java `HttpClient`
- Web APIs
- JSON

**Σημείωση:** Το εργαστήριο χρησιμοποιεί την ενσωματωμένη βιβλιοθήκη `java.net.http` της Java. Δεν απαιτούνται εξωτερικά dependencies για τα παραδείγματα.

---

<p align="center">
  <b>Java HTTP Client Lab</b><br>
  Educational Java Programming Project
</p>
