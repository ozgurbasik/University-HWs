import sys

class Serverdata:
    def __init__(self):
        self.domain_number = 0
        self.type_number = 0
        self.protocol_number = 0
        self.is_created = False

    def socketcreator(self, domain_number, type_number, protocol_number):
        self.domain_number = domain_number
        self.type_number = type_number
        self.protocol_number = protocol_number
        
        if domain_number == 4 and type_number == 1 and protocol_number == 1:
            print("Server: Server is created\nServer: Server is listening")
            self.is_created = True
            return 1
        else:
            if domain_number != 4:
                print("Server: Domain number is not true")
            elif type_number != 1:
                print("Server: Type number is not true")
            elif protocol_number != 1:
                print("Server: Protocol number is not true")
            return 0
    
    def serveraccept(self, port_number):
        if port_number == 9000:
            print("Server: Connected to the server")
            return True
        else:
            print("Server: Connection denied")
            return False
            
    def serverreader(self, message):
        if message == "Hello" or message == "There_is_no_answer":
            print("Server: Access Denied")
            return False
        elif message == "Access9000":
            print("Server: Client Address= 9000-9000 , 9000")
            print("Server: Message is Access9000 access permitted")
            return True
        elif message == "Access5000":
            print("Server: Client Address= 9000-9000 , 5000")
            print("Server: Message is Access5000 access permitted")
            return True
        elif message == "End":
            print("Server: Access Denied")
            return False
        elif message == "end":
            print("Server: Server closed")
            return "close"
        else:
            print("Server: Access Denied")
            return False

class Clientmy:
    def __init__(self):
        self.domain_number = 0
        self.type_number = 0
        self.protocol_number = 0
        self.is_created = False
        self.port_number = 0
    
    def clientcreator(self, domain_number, type_number, protocol_number):
        self.domain_number = domain_number
        self.type_number = type_number
        self.protocol_number = protocol_number
        
        if domain_number == 4 and type_number == 1 and protocol_number == 1:
            print("Client: Client is created")
            print("Client: Client is ready to connection")
            self.is_created = True
            return 1
        else:
            return 0
    
    def clientconnect(self):
        print("Client: Send connection demand to the server")
        print("Client: Enter the port number:")
        self.port_number = input()
        return int(self.port_number)
    
    def clientwriter(self, server):
        while True:
            print("Client: Enter the message:")
            message = input()
            
            response = server.serverreader(message)
            
            if response == "close":
                break
            elif response:
                if message == "Access9000":
                    print("Client: Round Trip Time is high.Check internet connection.")
                elif message == "Access5000":
                    print("Client:Round Trip Time can be accepted.")
            else:
                print("Client:Connection not completed.")


if __name__ == "__main__":

    print("Enter domain number:")
    domain_number = int(input())
    print("Enter type number:")
    type_number = int(input())
    print("Enter protocol number:")
    protocol_number = int(input())
    
    server = Serverdata()
    
    if server.socketcreator(domain_number, type_number, protocol_number) == 0:
        sys.exit()
    
    client = Clientmy()
    
    if client.clientcreator(domain_number, type_number, protocol_number) == 0:
        sys.exit()
    
    port_number = client.clientconnect()
    
    if server.serveraccept(port_number):
        client.clientwriter(server)