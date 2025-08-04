import { createClient } from "@supabase/supabase-js";
const supabaseUrl = "https://okzdcxaaajvvelupyvio.supabase.co";
const supabaseKey =
  "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Im9remRjeGFhYWp2dmVsdXB5dmlvIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTI0OTkwMTMsImV4cCI6MjA2ODA3NTAxM30.2TgRZJzqj2tfZ0xkV82Y4ilYMvr2wMzueSifD2N6yY4";
const supabase = createClient(supabaseUrl, supabaseKey);

export default supabase;
