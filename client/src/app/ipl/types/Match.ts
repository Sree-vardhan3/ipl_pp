
export class Match {
 matchId:number;
 firstTeamId:number;
 secondTeamId: number;
 matchDate: Date;
 venue:string;
 result:string;
 status:string;
 winnerTeamId:number;
 constructor(matchId:number,firstTeamId:number,secondTeamId:number,matchDate:Date,venue:string,result:string,status:string,winnerTeamId:number){
    this.matchId=matchId;
    this.firstTeamId=firstTeamId;
    this.secondTeamId=secondTeamId;
    this.matchDate=matchDate;
    this.venue=venue;
    this.result=result;
    this.status=status;
    this.winnerTeamId=winnerTeamId;
 }
 displayInfo():void{
    console.log(`Match ID: ${this.matchId}, First Team ID: ${this.firstTeamId}, Second Team ID: ${this.secondTeamId}, Match Date: ${this.matchDate}, Venue: ${this.venue}, Result: ${this.result}, Status: ${this.status}, Winner Team ID: ${this.winnerTeamId}`);
 }
}