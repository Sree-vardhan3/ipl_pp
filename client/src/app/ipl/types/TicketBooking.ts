
export class TicketBooking {
    bookingId: number;
    email: string;
    matchId:number;
    numberOfTickets: number;
    constructor(bookingId: number, email:string, matchId:number,numberOfTickets:number){
        this.bookingId=bookingId;
        this.email=email;
        this.matchId=matchId;
        this.numberOfTickets=numberOfTickets;
    }
    displayInfo(){
        console.log(`Booking ID: ${this.bookingId}, Email: ${this.email}, Match ID: ${this.matchId}, Number Of Tickets: ${this.numberOfTickets}`);
    }
}