-- day22_web_architecture.sql
-- Computer Networks Reference: DNS, HTTP/HTTPS, and Web Security

-- ===================================================
-- 1. WHAT HAPPENS WHEN YOU TYPE A URL & HIT ENTER?
-- ===================================================
-- Step 1: DNS Lookup -> Resolves domain name (google.com) to IP address (142.250.190.46)
-- Step 2: TCP Handshake -> Establishes a 3-way connection (SYN -> SYN-ACK -> ACK) with server
-- Step 3: HTTP Request -> Browser sends a GET/POST request (e.g., GET /index.html)
-- Step 4: Server Response -> Server processes request and returns status (200 OK) + HTML/CSS/JS
-- Step 5: Rendering -> Browser parses files and displays the UI to the user


-- ===================================================
-- 2. HTTP VS. HTTPS (THE ROLE OF SSL/TLS)
-- ===================================================
-- HTTP (Port 80): Plaintext communication. Anyone on the path (ISPs, hackers on public Wi-Fi) 
--                 can capture packets and read raw sensitive data (passwords, credit cards).
--
-- HTTPS (Port 443): Encrypted communication using SSL/TLS protocols.
--                   Data is scrambled into unreadable cryptographic ciphertext BEFORE it leaves 
--                   your device. Only the targeted server can decrypt it.


-- ===================================================
-- 3. DNS SPOOFING (DNS POISONING)
-- ===================================================
-- Attack Vector: Hackers modify the records on a DNS server.
-- Result: When a user requests a legitimate domain (e.g., mybank.com), the hacked DNS returns 
--         the IP address of a malicious fake clone website, leading to phishing and credential theft.
