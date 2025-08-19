export class AuthRequest{
   username:String;
   password:String;

}

export interface AuthResponse {
  token: string;
}