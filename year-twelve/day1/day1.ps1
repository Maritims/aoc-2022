# Run where you live.
Set-Location -Path $PSScriptRoot

function Solve {
    param(
        [string]$FileName,
        [boolean]$Descending
    )
    @(Get-Content $FileName | Group-Object -NoElement | Sort-Object -Property @{Expression='Count'; Descending=$Descending} | Select-Object -First 3 -Property Name).Name | ForEach-Object { $sum = 1; } {
        $sum = $sum * $_;
    }
    return $sum
}

$true,$false | ForEach-Object {
    $Descending = $_
    "test.txt","input.txt" | ForEach-Object -Begin { $part = 1 } {
        "Day 1.${part} ($_): {0}" -f (Solve -FileName $_ -Descending $Descending)
        $part++
    }
    $part = 1
}