<html>
<head>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
</head>
<body>
 <div class="border" style="margin-top: 100px">
    <form action="addplayer" method="post">
    <table class="" align="center">
      <tbody>
         <tr><td>Name</td><td><input type="text" name="name" placeholder="Enter Player Name"></td></tr>
         <tr><td>Age</td><td><input type="text" name="age" placeholder="Enter Player Age"></td></tr>
         <tr><td>Role</td><td>
         <select name="role">
           <option>----select role-----</option>
           <option value="Batter">Batter</option>
           <option value="Bowler">Bowler</option>
           <option value="AllRounder">All Rounder</option>
           <option value="Fielder">Fielder</option>
           <option value="WicketKeeper">Wicket Keeper</option>
         </select></td></tr>
         <tr><td>Matches</td><td><input type="text" name="matches" placeholder="Enter Matches Count"></td></tr>
         <tr><td>Scored Runs</td><td><input type="text" name="runs" placeholder="Enter Scored Runs"></td></tr>
         <tr><td>Address</td><td><input type="text" name="address" placeholder="Enter Address"></td></tr>
         <tr><td><button type="submit" class="btn btn-primary">Add</button>&nbsp;&nbsp;<button type="reset" class="btn btn-info">Clear</button></td></tr>
         <tr><td></td></tr><tr><td></td></tr>
         <tr><td><a href="allplayers">All Players</a></td></tr>
      </tbody>
    </table>
    </form>
 </div>
</body>
</html>
