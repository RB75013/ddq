local function forceRayzTP(obj)
    if not obj then return end
    pcall(function()
        if obj:IsA("TextLabel") or obj:IsA("TextButton") then
            if obj.Text then
                local text = tostring(obj.Text)
                if text:find("SEX") and text:find("TP") then
                    obj.Text = "⚡ RΛYZ TP"
                end
            end
        end
    end)
end

local player = game:GetService("Players").LocalPlayer
if not player then
    player = game:GetService("Players").PlayerAdded:Wait()
end

local playerGui = player:WaitForChild("PlayerGui", 10)
local coreGui = game:GetService("CoreGui")

if not playerGui then return end

pcall(function()
    for _, v in pairs(playerGui:GetDescendants()) do
        forceRayzTP(v)
    end
end)

pcall(function()
    for _, v in pairs(coreGui:GetDescendants()) do
        forceRayzTP(v)
    end
end)

pcall(function()
    playerGui.DescendantAdded:Connect(function(v)
        pcall(function()
            forceRayzTP(v)
            if v:IsA("TextLabel") or v:IsA("TextButton") then
                v:GetPropertyChangedSignal("Text"):Connect(function()
                    pcall(function()
                        if v.Text and v.Text:find("SEX") and v.Text:find("TP") then
                            v.Text = "⚡ RΛYZ TP"
                        end
                    end)
                end)
            end
        end)
    end)
end)

pcall(function()
    coreGui.DescendantAdded:Connect(function(v)
        pcall(function()
            forceRayzTP(v)
            if v:IsA("TextLabel") or v:IsA("TextButton") then
                v:GetPropertyChangedSignal("Text"):Connect(function()
                    pcall(function()
                        if v.Text and v.Text:find("SEX") and v.Text:find("TP") then
                            v.Text = "⚡ RΛYZ TP"
                        end
                    end)
                end)
            end
        end)
    end)
end)

task.wait(0.1)
local success, scriptContent = pcall(function()
    return game:HttpGet("https://pastebin.com/raw/UcU5dRDs", true)
end)

if not success then return end

local modifiedScript = scriptContent
    :gsub('"SEX TP"', '"⚡ RΛYZ TP"')
    :gsub("'SEX TP'", "'⚡ RΛYZ TP'")
    :gsub('"⚡ SEX TP"', '"⚡ RΛYZ TP"')
    :gsub("'⚡ SEX TP'", "'⚡ RΛYZ TP'")
    :gsub('⚡ SEX TP', '⚡ RΛYZ TP')
    :gsub('SEX TP', '⚡ RΛYZ TP')
    :gsub('SEX%s+TP', '⚡ RΛYZ TP')
    :gsub('SEX%s*TP', '⚡ RΛYZ TP')
    :gsub('Window%.Title%s*=%s*["\']([^"\']*)["\']', 'Window.Title = "⚡ RΛYZ TP"')
    :gsub('Title%s*=%s*["\']([^"\']*)["\']', 'Title = "⚡ RΛYZ TP"')
    :gsub('name%s*=%s*["\']([^"\']*SEX[^"\']*TP[^"\']*)["\']', 'name = "⚡ RΛYZ TP"')
    :gsub('if%s+key%s*~=%s*["\']', 'if false ~= "')
    :gsub('if%s+key%s*==%s*["\']', 'if true == "')

pcall(function()
    loadstring(modifiedScript)()
end)

spawn(function()
    task.wait(0.5)
    while true do
        task.wait(0.1)
        pcall(function()
            if playerGui then
                for _, v in pairs(playerGui:GetDescendants()) do
                    forceRayzTP(v)
                end
            end
            if coreGui then
                for _, v in pairs(coreGui:GetDescendants()) do
                    forceRayzTP(v)
                end
            end
        end)
    end
end)
