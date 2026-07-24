-- day21_networking.sql
-- Computer Networks Reference: OSI Model & Transport Layer Protocols

-- ===================================================
-- 1. THE OSI 7-LAYER MODEL
-- ===================================================
-- Layer 7: APPLICATION  -> HTTP, HTTPS, SMTP, DNS (User Interface)
-- Layer 6: PRESENTATION -> Encryption, Compression, Formatting (JSON/XML)
-- Layer 5: SESSION      -> Manages connection sessions between apps
-- Layer 4: TRANSPORT    -> End-to-end data delivery (TCP, UDP)
-- Layer 3: NETWORK      -> Routing data packets using IP addresses (Routers)
-- Layer 2: DATA LINK    -> Node-to-node frame transfer using MAC addresses
-- Layer 1: PHYSICAL     -> Physical cables, radio waves, electrical signals


-- ===================================================
-- 2. TCP VS. UDP (TRANSPORT LAYER L4)
-- ===================================================
--
-- A. TCP (Transmission Control Protocol): "Certified Mail"
--    - Connection-Oriented: Performs 3-Way Handshake (SYN, SYN-ACK, ACK)
--    - Reliable: Guarantees packet delivery, retransmits lost packets, preserves order.
--    - Overhead: Slower due to handshakes and error checks.
--    - Used for: File downloads (Patch updates), Web Browsing (HTTP), Emails.
--
-- B. UDP (User Datagram Protocol): "Postcard"
--    - Connectionless: Direct transmission without handshakes ("fire and forget").
--    - Unreliable: No guarantees of delivery, no retransmissions, no order check.
--    - Overhead: Blazing fast with minimal headers.
--    - Used for: Real-time gameplay coordinates, live video streams, VoIP calls.
